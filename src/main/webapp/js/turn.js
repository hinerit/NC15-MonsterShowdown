

document.addEventListener("DOMContentLoaded", () => {
    initBattleEvents();
});


function initBattleEvents() {
    const userActionContainer = document.querySelector('.user-action');
    const userActionsContainer = document.querySelectorAll('[data-action]')

    if (!userActionContainer) {
        console.warn("Contenitore .user-action non trovato nella pagina.");
        return;
    }
userActionsContainer.forEach( el => el.addEventListener('click', async function (event) {
    document.querySelector(".user-action").classList.remove("active");
    // Trova l'elemento cliccato (o il suo antenato) che possiede l'attributo data-action
    const actionElement = event.target.closest('[data-action]');
    if (!actionElement) return;

    const actionType = actionElement.getAttribute('data-action');
    const dataPosition = actionElement.getAttribute('data-position');
    //Gestione Switch Dead
    if (actionType === "substituteDead") {
        document.querySelector(".container-DoSwitch").classList.toggle("active");
        const nomeMostro = actionElement.querySelector('h6')?.innerText;

        console.log(`Switch mostro -> Posizione target: ${dataPosition}, Nome: ${nomeMostro}`);

        // Invia la richiesta di switch alla servlet
        sendTurnAction("substituteDead", parseInt(dataPosition), parseInt(dataPosition));
        await sleep(2000);
    }
    // GESTIONE SELEZIONE MOSSA
    if (actionType === "moves") {
        const moveLayout = event.target.closest('.moves-layout');
        if (!moveLayout) return;

        const dataMove = moveLayout.getAttribute('data-move');
        const nomeMossa = moveLayout.querySelector('h6')?.innerText;

        console.log(`Esecuzione mossa -> Posizione mostro: ${dataPosition}, Data-Move: ${dataMove}, Nome: ${nomeMossa}`);

        // Invia la mossa selezionata alla servlet
        sendTurnAction("move", parseInt(dataMove), parseInt(dataPosition));
        await sleep(2000);

    }

    // GESTIONE SOSTITUZIONE MOSTRO (SWITCH)
    if (actionType === "switch") {

        const nomeMostro = actionElement.querySelector('h6')?.innerText;

        console.log(`Switch mostro -> Posizione target: ${dataPosition}, Nome: ${nomeMostro}`);

        // Invia la richiesta di switch alla servlet
        sendTurnAction("switch", parseInt(dataPosition), parseInt(dataPosition));
        await sleep(2000);

    }
    document.querySelector(".user-action").classList.add("active");
}))
}

/**
 * Invia la richiesta AJAX alla servlet /turnServlet tramite fetch API
 * @param {string} actionType - 'move', 'switch' o 'substituteDead'
 * @param {number} targetValue - Indice della mossa (0/1) o posizione del mostro
 */

function sendTurnAction(actionType, targetValue, position) {
    const contextPath = window.contextPath || "";
    const endpoint = `${contextPath}/turnServlet`;

    const payload = {
        action: actionType,
        value: targetValue
    };

    fetch(endpoint, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json; charset=UTF-8',
            'Accept': 'application/json'
        },
        body: JSON.stringify(payload)
    })
        .then(response => {
            if (!response.ok) {
                alert(`Errore nella comunicazione con il server (Status ${response.status})`);
            }
            return response.json();
        })
        .then(data => {
            handleTurnResponse(data, position, actionType);
        })
        .catch(error => {
            console.error("Errore durante l'invio del turno:", error);
        });
}

/**
 * Funzione di dispatching per la gestione della risposta JSON prodotta da TurnHandler
 * @param {Object} jsonResponse - Oggetto JSON deserializzato
 * @param position
 * @param actionType
 */
async function handleTurnResponse(jsonResponse, position, actionType) {
    console.log("JSON di risposta dal server:", jsonResponse);
    if (jsonResponse.errore) {
        //GESTIONE STRINGA ERRORE
    }


    // =========================================================================
    // 1. GESTIONE FASE MOSSA UTENTE (userMovePhase)
    // =========================================================================

    if (jsonResponse.userMovePhase) {
        const userPhase = jsonResponse.userMovePhase;

        // --- Log dell'azione utente ---

        if (userPhase.logPhase) {
            appendBattleLog(userPhase.logPhase);
        }
        await sleep(500);
        if (actionType !== "switch" && actionType !== "substituteDead") {
            // --- Aggiornamento HP del mostro utente ---
            if (userPhase.MonsterHp !== undefined && userPhase.MonsterMaxHp !== undefined) {
                updateMonsterHPUI(userPhase.MonsterHp, userPhase.MonsterMaxHp);
                // AGGIUNGI QUI IL TUO CODICE (es. effetto visivo barra HP mostro)
            }

            // --- Aggiornamento HP del Boss ---
            if (userPhase.BossHP !== undefined && userPhase.BossMaxHP !== undefined) {
                updateBossHPUI(userPhase.BossHP, userPhase.BossMaxHP);
                // AGGIUNGI QUI IL TUO CODICE (es. effetto visivo danno sul boss)
            }

        } else {
            setActiveMonsterUI(position);
        }
        if (actionType === "substituteDead"){
            return
        }

    }


    // =========================================================================
    // 2. GESTIONE PRIMA FASE CHECK MORTI (DeathPhase1)
    // =========================================================================
    if (jsonResponse.DeathPhase1) {
        const death1 = jsonResponse.DeathPhase1;

        // --- Stato della battaglia (Win, Lost, OnGoing) ---
        if (death1.BattleState) {
            handleBattleState(death1.BattleState);
            // AGGIUNGI QUI IL TUO CODICE (es. mostra schermata di vittoria/sconfitta)
        }

        // --- Flag di richiesta cambio mostro forzato (Switch-in) ---
        if (death1["Switch-in"] !== undefined) {
            const needSwitch = death1["Switch-in"];
            if (needSwitch) {
                console.log("chiamo deadSwitch");
                DeadSwitch(position);
                }
        }

    }

    // =========================================================================
    // 4. GESTIONE VERIFICA STATI PROPRII - FASE 1 (CheckStatusPropri)
    // =========================================================================
    if (jsonResponse.CheckStatusPropri) {
        const status = jsonResponse.CheckStatusPropri;
        updateMonsterStatusIcons(status);
        // AGGIUNGI QUI IL TUO CODICE (es. aggiornamento badge degli stati sul mostro)
    }

    // =========================================================================
    // 5. GESTIONE VERIFICA STATI BOSS - FASE 1 (CheckStatusBoss)
    // =========================================================================
    if (jsonResponse.CheckStatusBoss) {
        const statusBoss = jsonResponse.CheckStatusBoss;
        updateBossStatusIcons(statusBoss);
        // AGGIUNGI QUI IL TUO CODICE (es. aggiornamento badge degli stati sul boss)
    }
    await sleep(500);





    // =========================================================================
    // 6. GESTIONE TURNO DEL BOSS (BossTurn)
    // =========================================================================
    if (jsonResponse.BossTurn) {
        const bossTurn = jsonResponse.BossTurn;

        // --- Log dell'azione del Boss ---
        if (bossTurn.LogPhase) {
            appendBattleLog(bossTurn.LogPhase);
            // AGGIUNGI QUI IL TUO CODICE (es. animazione attacco del boss)
        }

        // --- Aggiornamento HP del mostro utente ---
        if (bossTurn.MonsterHp !== undefined && bossTurn.MonsterMaxHp !== undefined) {
            updateMonsterHPUI(bossTurn.MonsterHp, bossTurn.MonsterMaxHp);
            // AGGIUNGI QUI IL TUO CODICE
        }

        // --- Aggiornamento HP del Boss ---
        if (bossTurn.BossHP !== undefined && bossTurn.BossMaxHP !== undefined) {
            updateBossHPUI(bossTurn.BossHP, bossTurn.BossMaxHP);
            // AGGIUNGI QUI IL TUO CODICE
        }
    }

    // =========================================================================
    // 7. GESTIONE SECONDA FASE CHECK MORTI (DeathPhase2)
    // =========================================================================
    if (jsonResponse.DeathPhase2) {
        const death2 = jsonResponse.DeathPhase2;

        if (death2.BattleState) {
            handleBattleState(death2.BattleState);
            // AGGIUNGI QUI IL TUO CODICE
        }

        if (death2["Switch-in"] !== undefined) {
            const needSwitch = death2["Switch-in"];
            if (needSwitch) {
                console.log("chiamo deadSwitch");
                DeadSwitch(position);
            }
        }

    }

    // =========================================================================
    // 8. GESTIONE VERIFICA STATI PROPRII - FASE 2 (CheckStatusPropri2)
    // =========================================================================
    if (jsonResponse.CheckStatusPropri2) {
        const status2 = jsonResponse.CheckStatusPropri2;
        updateMonsterStatusIcons(status2);
        // AGGIUNGI QUI IL TUO CODICE
    }

    // =========================================================================
    // 9. GESTIONE VERIFICA STATI BOSS - FASE 2 (CheckStatusBoss2)
    // =========================================================================
    if (jsonResponse.CheckStatusBoss2) {
        const statusBoss2 = jsonResponse.CheckStatusBoss2;
        updateBossStatusIcons(statusBoss2);
        // AGGIUNGI QUI IL TUO CODICE
    }

    // =========================================================================
    // 10. GESTIONE FASE FINE TURNO (EndTurn)
    // =========================================================================
    if (jsonResponse.EndTurn) {
        const endTurn = jsonResponse.EndTurn;

        // --- Log fine turno per il mostro (es. danni da veleno, bruciatura, cura) ---
        if (endTurn.LogEndTurnMonster) {
            appendBattleLog(endTurn.LogEndTurnMonster);
        }

        // --- Log fine turno per il boss ---
        if (endTurn.LogEndTurnBoss) {
            appendBattleLog(endTurn.LogEndTurnBoss);
        }
    }

    // =========================================================================
    // 11. GESTIONE TERZA FASE CHECK MORTI (DeathPhaseEnd)
    // =========================================================================
    if (jsonResponse.DeathPhaseEnd) {
        const deathEnd = jsonResponse.DeathPhaseEnd;

        if (deathEnd.BattleState) {
            handleBattleState(deathEnd.BattleState);
            // AGGIUNGI QUI IL TUO CODICE
        }

        if (deathEnd["Switch-in"] !== undefined) {
            const needSwitch = deathEnd["Switch-in"];
            if (needSwitch) {
                console.log("chiamo deadSwitch");
                DeadSwitch(position);
            }
        }

        if (deathEnd.logPhase) {
            appendBattleLog(deathEnd.logPhase);
        }
    }

    // =========================================================================
    // 12. GESTIONE VERIFICA STATI PROPRII - FASE 3 (CheckStatusPropri3)
    // =========================================================================
    if (jsonResponse.CheckStatusPropri3) {
        const status3 = jsonResponse.CheckStatusPropri3;
        updateMonsterStatusIcons(status3);
        // AGGIUNGI QUI IL TUO CODICE
    }

    // =========================================================================
    // 13. GESTIONE VERIFICA STATI BOSS - FASE 3 (CheckStatusBoss3)
    // =========================================================================
    if (jsonResponse.CheckStatusBoss3) {
        const statusBoss3 = jsonResponse.CheckStatusBoss3;
        updateBossStatusIcons(statusBoss3);
        // AGGIUNGI QUI IL TUO CODICE
    }
}

// =============================================================================
// FUNZIONI SUPPORTO AGGIORNAMENTO INTERFACCIA (DOM)
// =============================================================================
function DeadSwitch(position){

    const newStats = document.querySelector(`[data-position="`+ position +`"].container-MonsterStats`);
    if (newStats) newStats.classList.add('death');

    const newMovesTitle = document.querySelector(`.monsterMoves h5[data-position="`+ position +`"]`);
    if (newMovesTitle) newMovesTitle.classList.add('death');

    const newMoves = document.querySelector(`[data-position="`+ position +`"].container-moves`)
    if (newMoves) newMoves.classList.add('death');

    const newSwitch = document.querySelectorAll(`[data-position="`+ position +`"].monster-party-member`)
    if (newSwitch) newSwitch.forEach(el => el.classList.add('death'));

    const switchPanel = document.querySelector(".container-DoSwitch");
    if(switchPanel) switchPanel.classList.add("active");
}
function appendBattleLog(message) {
    if (!message || message.trim() === "") return;
    const logWrapper = document.querySelector('.log-wrapper');
    if (logWrapper) {
        const p = document.createElement('p');
        p.className = 'log-text';
        p.innerHTML = message;
        logWrapper.appendChild(p);
        logWrapper.scrollTop = logWrapper.scrollHeight;
    }
}

function updateMonsterHPUI(currentHp, maxHp) {
    const activeMonster = document.querySelector('.container-MonsterStats.active-monster');
    if (activeMonster) {
        const hpText = activeMonster.querySelector('.number-hp-monster span');
        if (hpText) hpText.textContent = currentHp;

        const hpBar = activeMonster.querySelector('.hp-bar');
        if (hpBar) {
            const percentage = (currentHp * 100/ maxHp) ;
            hpBar.style.width = percentage + '%';
        }
    }
}

function updateBossHPUI(currentHp, maxHp) {
    const bossContainer = document.getElementById('container-bossStats');
    if (bossContainer) {
        const percentage = currentHp*100/maxHp;
        const hpText = document.querySelector("#number-hp-boss span");

        if (hpText) hpText.innerHTML = percentage;

        const hpBar = bossContainer.querySelector('.hp-bar');
        if (hpBar) hpBar.style.width = percentage + '%';
    }
}

function setActiveMonsterUI(newIndex) {
    document.querySelectorAll('.container-MonsterStats').forEach(el => el.classList.remove('active-monster'));
    document.querySelectorAll('.monsterMoves h5').forEach(el => el.classList.remove('active-Title'));
    document.querySelectorAll('.container-moves').forEach(el => el.classList.remove('active-moves'));
    document.querySelectorAll('.monster-party-member').forEach(el => el.classList.add('active-switch'));

    const newStats = document.querySelector(`[data-position="`+ newIndex +`"].container-MonsterStats`);
    if (newStats) newStats.classList.add('active-monster');
    const newMovesTitle = document.querySelector(`.monsterMoves h5[data-position="`+ newIndex +`"]`);
    if (newMovesTitle) newMovesTitle.classList.add('active-Title');
    const newMoves = document.querySelector(`[data-position="`+ newIndex +`"].container-moves`)
    if (newMoves) newMoves.classList.add('active-moves');
    const newSwitch = document.querySelectorAll(`[data-position="`+ newIndex +`"].monster-party-member`)
    if (newSwitch) newSwitch.forEach(el => el.classList.remove('active-switch'));
}

function handleBattleState(state) {
    if (state === 'Win') {
        console.log("Vittoria!");
    } else if (state === 'Lost') {
        console.log("Sconfitta!");
    }
}

function updateMonsterStatusIcons(statusMap) {
    const activeMonster = document.querySelector('.container-MonsterStats.active-monster .status-container');
    if (!activeMonster) return;
    activeMonster.innerHTML = '';
    for (const [effect, active] of Object.entries(statusMap)) {
        if (active) {
            const badge = document.createElement('span');
            badge.className = `status-badge ${effect.toLowerCase()}`;
            badge.textContent = effect;
            activeMonster.appendChild(badge);
        }
    }
}

function updateBossStatusIcons(statusMap) {
    const bossStatusContainer = document.querySelector('#container-bossStats .status-container');
    if (!bossStatusContainer) return;
    bossStatusContainer.innerHTML = '';
    for (const [effect, active] of Object.entries(statusMap)) {
        if (active) {
            const badge = document.createElement('span');
            badge.className = `status-badge ${effect.toLowerCase()}`;
            badge.textContent = effect;
            bossStatusContainer.appendChild(badge);
        }
    }
}

function sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
}