<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:if test="${error !=null}">
    <div class="error pop-up">
        <div class="wrapper-pop-up">
            <div class="svg-popup"><a href="#"><img src="${pageContext.request.contextPath}/images/x-close.svg" alt="chiudi pop-up"></a>
            </div>
            <p>${error}</p>
        </div>
    </div>
    <c:remove var="error" scope="session"/>
</c:if>

<c:if test="${success !=null}">
    <div class="success pop-up">
        <div class="wrapper-pop-up">
        <div class="svg-popup"><a href="#"><img src="${pageContext.request.contextPath}/images/x-close.svg" alt="chiudi pop-up"></a></div>
        <p>${success}</p>
        </div>
    </div>
    <c:remove var="success" scope="session"/>
</c:if>