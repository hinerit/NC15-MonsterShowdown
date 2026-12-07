<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&display=swap" rel="stylesheet">
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, height=device-height, initial-scale=1.0"/>
    <link rel="stylesheet" href="css/reset.css" type="text/css"/>
    <link rel="stylesheet" href="css/main.css" type="text/css"/>
    <title>Battaglia - Monster Showdown</title>
</head>
<body id="battle">
<jsp:include page="/fragments/pop-up.jsp"/>
<jsp:include page="/fragments/header.jsp"/>
<c:choose>
        <c:when test="${TeamSelected != null && BossSelected != null}">
            <div class="container-DoSwitch">
                <div>
                    <h5>Il tuo Mostro è morto, chi entra in campo?</h5>
                    <div class="monster-party">
                        <c:forEach items="${TeamSelected.party}" var="monster" varStatus="loop">
                            <div data-action="substituteDead" data-position="${loop.index}" class="monster-party-member ${monster != TeamSelected.active ? 'active-switch' : ''}">
                                <div class="head-monster-switch">
                                    <h6>${monster.nome}</h6>
                                </div>
                                <div class="body-monster-switch">
                                    <img src="${pageContext.request.contextPath}/images/monster/${monster.immagine}">
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </div>
                </div>



            <div class="container-battleThing">
    <div class="battle-container">
            <div class="monster-container">
        <c:forEach items="${TeamSelected.party}" var="monster" varStatus="loop">
                <div data-position="${loop.index}" class="container-MonsterStats ${monster == TeamSelected.active ? 'active-monster' : ''}">
                    <img src="${pageContext.request.contextPath}/images/monster/${monster.immagine}">
                    <div class="stats-monster">
                        <h6>${monster.nome}</h6>
                        <div class="hp-section">
                            <div class="hp-bar-full">
                                <div class="hp-bar"></div>
                            </div>
                            <p class="number-hp-monster" data-hp="${loop.index}"><span>${monster.hp}</span>/${monster.maxHp}</p>
                        </div>
                        <div class="status-container"></div>
                    </div>
                </div>
        </c:forEach>
            </div>
        <div class="boss-container">
            <div id="container-bossStats">
                <h6>${BossSelected.nome}</h6>
                <div class="hp-section">
                    <div class="hp-bar-full">
                        <div class="hp-bar"></div>
                    </div>
                    <p id="number-hp-boss"><span>100</span>%</p>
                </div>
                <div class="status-container"></div>
            </div>
            <img src="${pageContext.request.contextPath}/images/boss/${BossSelected.immagine}">
        </div>
    </div>
            <div id="log">
                <div class="headLog"><h4>Battle Log:</h4></div>
                <div class="log-wrapper">
                    <p class="log-text"></p>
                </div>

            </div>
            </div>



            <div class="user-action active">
                <div class="monsterMoves">
                    <c:forEach items="${TeamSelected.party}" var="monster" varStatus="loop">
                        <h5 data-position="${loop.index}" class="${monster == TeamSelected.active ? 'active-Title' : ''}">Cosa farà ${monster.nome}?</h5>
                        <div data-action="moves" data-position="${loop.index}" class="container-moves ${monster == TeamSelected.active ? 'active-moves' : ''}">
                            <div class="moves-layout" data-move="0">
                                <h6>${monster.mosse[0].nome}</h6>
                                <table>
                                    <tr>
                                        <td><strong>Potenza:</strong></td>
                                        <td><strong>Tipo:</strong></td>
                                    </tr>
                                    <tr>
                                        <td>${monster.mosse[0].danno}</td>
                                        <td>${monster.mosse[0].tipo}</td>
                                    </tr>
                                    <tr>
                                        <td><strong>Stato infl.</strong></td>
                                        <td><strong>Stato sub.</strong></td>
                                    </tr>
                                    <tr>
                                        <td>${monster.mosse[0].stato_inflitto}</td>
                                        <td>${monster.mosse[0].stato_subito}</td>
                                    </tr>
                                </table>
                            </div>
                            <div class="moves-layout" data-move="1">
                                <h6>${monster.mosse[1].nome}</h6>
                                <table>
                                    <tr>
                                        <td><strong>Potenza:</strong></td>
                                        <td><strong>Tipo:</strong></td>
                                    </tr>
                                    <tr>
                                        <td>${monster.mosse[1].danno}</td>
                                        <td>${monster.mosse[1].tipo}</td>
                                    </tr>
                                    <tr>
                                        <td><strong>Stato infl.</strong></td>
                                        <td><strong>Stato sub.</strong></td>
                                    </tr>
                                    <tr>
                                        <td>${monster.mosse[1].stato_inflitto}</td>
                                        <td>${monster.mosse[1].stato_subito}</td>
                                    </tr>
                                </table>
                            </div>
                        </div>
                    </c:forEach>
                </div>

                <div class="field-stats">
                    <h5>Statistiche Creature</h5>
                    <div class="stats-box-wrapper">
                        <c:forEach items="${TeamSelected.party}" var="monster">
                            <div class="monster-live-stats">
                                <h6>${monster.nome}</h6>
                                <table class="stats-table">
                                    <tr>
                                        <td><strong>Attacco:</strong></td>
                                        <td>${monster.attacco}</td>
                                    </tr>
                                    <tr>
                                        <td><strong>Difesa:</strong></td>
                                        <td>${monster.difesa}</td>
                                    </tr>
                                </table>
                            </div>
                        </c:forEach>
                    </div>
                </div>

                <div class="switch">
                    <h5>Vuoi cambiare mostro?</h5>
                    <div class="monster-party">
                    <c:forEach items="${TeamSelected.party}" var="monster" varStatus="loop">
                        <div data-action="switch" data-position="${loop.index}" class="monster-party-member ${monster != TeamSelected.active ? 'active-switch' : ''}">
                            <div class="head-monster-switch">
                                <h6>${monster.nome}</h6>
                            </div>
                            <div class="body-monster-switch">
                                <img src="${pageContext.request.contextPath}/images/monster/${monster.immagine}">
                            </div>
                        </div>
                    </c:forEach>
                    </div>
                </div>
            </div>

</c:when>
    <c:otherwise>
        <div>
            <h2>Pagina non caricata correttamente! Riprova!</h2>
            <a href="${pageContext.request.contextPath}/home"></a>
        </div>
    </c:otherwise>
</c:choose>

</body>
<script>
    window.contextPath = "${pageContext.request.contextPath}";
</script>
<script src="${pageContext.request.contextPath}/js/turn.js"></script>
</html>
