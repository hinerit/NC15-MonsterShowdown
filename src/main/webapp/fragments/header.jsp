<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<header>
    <div class="inner-header">
        <div>
            <a class="logo-header" href="${pageContext.request.contextPath}/home" title="go to home"><img src="${pageContext.request.contextPath}/images/logo_MS.png" alt="Monster Showdown"/></a>
        </div>

        <c:if test="${UtenteLoggato != null}">
            <nav>
                <li><a class="nav-item"href="${pageContext.request.contextPath}/glossario.jsp" title="vai al glossario">Glossario</a></li>
                <div class="user-info">
                <li>
                    <a class="nav-item-1" href="javascript:void(0)">
                            ${UtenteLoggato.nome}
                        <img class="dropdown-caller" src="${pageContext.request.contextPath}/images/freccetta_bianca.svg" alt="freccia">
                    </a>
                </li>




            <div class="dropdown">
                <a href="${pageContext.request.contextPath}/myProfile">Il tuo Profilo</a>
                <c:if test="${UtenteLoggato.admin}">
                    <a href="${pageContext.request.contextPath}/controlPanel">Pannello di controllo</a>
                </c:if>
                <a href="${pageContext.request.contextPath}/slogin">Esci</a>
            </div>
        </div>
    </nav>
    </c:if>
</header>