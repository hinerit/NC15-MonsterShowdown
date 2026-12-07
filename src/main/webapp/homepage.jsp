<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:ital,wght@0,100..900;1,100..900&display=swap" rel="stylesheet">
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Homepage - Monster Showdown</title>
    <link rel="stylesheet" href="css/reset.css" type="text/css"/>
    <link rel="stylesheet" href="css/main.css" type="text/css"/>
</head>
<body>
<jsp:include page="/fragments/pop-up.jsp"/>
<jsp:include page="/fragments/header.jsp"/>
<div class="hero">
    <img class="hero-logo" src="${pageContext.request.contextPath}/images/logo_MS.png" alt="Monster Showdown">
    <img class="hero-freccia" src="${pageContext.request.contextPath}/images/freccetta_bianca.svg" alt="frecciaBianca">
</div>
<div class="team-builder-section section">
    <div class="section-wrap">
    <h2>Crea il tuo team!</h2>
    <p>Scegli 3 creature da portare con te in battaglia e sconfiggi i boss che ti si parano davanti!</p>
        <a class="button" href="${pageContext.request.contextPath}/teambuild-section" title="Go to teamBuild">Crea il tuo team</a>
    </div>
    <div>
        <img src="${pageContext.request.contextPath}/images/Ghost.png" alt="Ghost_monster">
    </div>
</div>
<div class="boss-section section">
    <div>
        <img src="${pageContext.request.contextPath}/images/scarecrow.png" alt="scarecrow_Boss">
    </div>
    <div class="section-wrap">
        <h2>Sconfiggi i Boss!</h2>
        <p>Hai creato il tuo team? Ora prova a farlo brillare in una boss battle per sbloccare nuovi Mostri!</p>
        <a class="button" href="${pageContext.request.contextPath}/battle.jsp" title="Go to Boss Battle">Sconfiggi un Boss!</a>
    </div>
</div>
<div class="boss-section section" id="glossario-section">
    <div class="section-wrap">
        <h2>Glossario</h2>
        <p>Hai perso, vero? Per costruire il tuo team prova a seguire il glossario dei termini! Imparerai cosa fanno gli stati in un battibaleno!</p>
        <a class="button" href="${pageContext.request.contextPath}/glossario.jsp" title="Go to Boss Battle">Glossario</a>
    </div>
</div>
</body>
</html>