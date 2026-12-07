<%--
  Created by IntelliJ IDEA.
  User: josep
  Date: 14/10/2026
  Time: 01:56
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&display=swap" rel="stylesheet">
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <link rel="stylesheet" href="css/reset.css" type="text/css"/>
    <link rel="stylesheet" href="css/main.css" type="text/css"/>
    <title>Glossario - Monster Showdown</title>
</head>
<body>
<jsp:include page="/fragments/pop-up.jsp"/>
<jsp:include page="/fragments/header.jsp"/>
<div id="glossario-section" class="section glossario">
    <h2>Termini comuni</h2>
    <h4>Mostri</h4>
    <p class="stato-text">I mostri sono i tuoi alleati in combattimento contro i Boss! Scegli una composizione variegata per mettere in difficoltà il nemico!</p>
    <h4>Boss</h4>
    <p class="stato-text">I Boss sono le infauste creature che infestano questa terra, usa i tuoi mostri per sconfiggerli e riporta la pace!</p>
    <h4>Mosse</h4>
    <p class="stato-text">Le mosse sono le azioni che i tuoi Mostri effettuano durante i combattimenti coi boss. Azioni diverse ti porteranno alla vittoria!</p>
    <h2>Glossario : effetti di Stato</h2>
    <p class="stato-text">Gli effetti di stato sono effetti che si applicano sui mostri. Questi potenti effetti possono potenziare, indebolire, ferire o addirittura curare i mostri durante le battaglie. Tieni a mente gli effetti di stato che puoi infliggere e puoi rimuovere quando costruisci il tuo team!</p>
    <div>
        <table>
            <tr>
                <td><strong>Icona</strong></td>
                <td><strong>Nome</strong></td>
                <td><strong>Effetto</strong></td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Potenziato</td>
                <td>I danni inflitti dai mostri affetti da Potenziato saranno raddoppiati!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Depotenziato</td>
                <td>I danni inflitti dai mostri affetti da Depotenziat saranno dimezzati!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Benedetto</td>
                <td>La cura subita dalle del mostro affetto da Benedetto sarà raddoppiata!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Avvelenato</td>
                <td>La cura subita dalle mosse del mostro da Avvelenato affetto sarà dimezzata!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Resistente</td>
                <td>I danni subiti dal mostro affetto da Resistente saranno dimezzati!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Debole</td>
                <td>I danni subiti dal mostro affetto da Debole saranno raddoppiati!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Protetto</td>
                <td>Il prossimo danno inflitto da una mossa a un mostro protetto gli infliggerà solo il 20% del danno, dopodichè lo stato Protetto verrà rimosso!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Medicato</td>
                <td>Alla fine del turno un mostro Medicato si curerà del 10% degli Hp totali, inoltre perderà sia lo status Medicato che lo status Bruciato!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Bruciato</td>
                <td>Alla fine del turno un mostro Bruciato perderà il 10% degli Hp totali!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Preparato</td>
                <td>Alla fine del turno un mostro Preparato guadagnerà lo status Potenziato e perderà lo status Preparato!</td>
            </tr>
            <tr>
                <td>Icona</td>
                <td>Pulito</td>
                <td>Alla fine del turno un mostro Pulito perderà tutti gli status, incluso Pulito!</td>
            </tr>

        </table>
    </div>

</div>
</body>
</html>
