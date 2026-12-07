function toggleMenu() {
    var menuToggle = document.getElementById('menuToggle');
    var mobileNav = document.getElementById('mobileNav');

    if (menuToggle && mobileNav) {
        menuToggle.classList.toggle('active');
        mobileNav.classList.toggle('active');
    }
}