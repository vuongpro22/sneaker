<%@page import="user.UserDTO"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <title>Luxe2AM</title>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

        <link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Mukta:300,400,700"> 
        <link rel="stylesheet" href="fonts/icomoon/style.css">

        <link rel="stylesheet" href="css/bootstrap.min.css">
        <link rel="stylesheet" href="css/magnific-popup.css">
        <link rel="stylesheet" href="css/jquery-ui.css">
        <link rel="stylesheet" href="css/owl.carousel.min.css">
        <link rel="stylesheet" href="css/owl.theme.default.min.css">

        <link rel="icon" type="image/png" href="images/favicon.ico">
        <link rel="stylesheet" href="css/aos.css">

        <link rel="stylesheet" href="css/style.css">
        <style>
            @media (max-width: 1200px) {
                .site-blocks-cover {
                    height: 80vh; /* Gi?m chi?u cao ?? không b? tràn màn hình */
                }
                .site-blocks-cover {
                    background-size: cover; /* Giúp hình ?nh ph? toàn b? khu v?c */
                    background-position: center; /* C?n gi?a hình ?nh */
                    background-repeat: no-repeat; /* Không l?p l?i hình */
                    height: 100vh; /* Chi?u cao b?ng 100% chi?u cao màn hình */
                    width: 100%; /* Chi?u r?ng 100% */
                }
                .col-md-5 {
                    margin-left: 0 !important;
                    margin-right: 0 !important;
                    text-align: center;
                }
                .site-blocks-cover3 .col-md-5{
                    margin-top: 200px;
                    margin-right: 0;
                }
                h1 {
                    font-size: 24px;
                }
                p {
                    font-size: 14px;
                }
                .site-blocks-cover2 {
                    display: none;
                }
                .site-blocks-cover3 {
                    display: flex;
                }
            }
            @media(min-width: 1201px){
                .site-blocks-cover3 {
                    display: none;
                }
            }

        </style>
    </head>
    <body>
        <%
            UserDTO loginUser = (UserDTO) session.getAttribute("LOGIN_USER");

        %>    
        <%-- searh bar --%>
        <div class="site-wrap">
            <header class="site-navbar" role="banner">
                <div class="site-navbar-top">
                    <div class="container">
                        <div class="row align-items-center">

                            <div class="col-6 col-md-4 order-2 order-md-1 site-search-icon text-left">
                                <form action="MainController" method="POST" class="site-block-top-search">
                                    <span class="icon icon-search2"></span>
                                    <input type="text" name="search" class="form-control border-0" placeholder="Search">
                                    <input type="hidden" name="action" value="Search">
                                </form>
                            </div>

                            <div class="col-12 mb-3 mb-md-0 col-md-4 order-1 order-md-2 text-center">
                                <div>
                                    <a href="home.jsp">
                                        <img style="width: 50%; padding: -100px" src="images/logo3.png">
                                    </a>
                                </div>
                            </div>
                            <%--login-cart-update account information -logout--%>
                            <div class="col-6 col-md-4 order-3 order-md-3 text-right">
                                <form action="MainController" method="POST">
                                    <div class="site-top-icons">
                                        <ul>
                                            <% if (loginUser == null) { %>
                                            <li><a href="login.jsp" class="log-in"><span class="icon icon-person"></span> Login</a></li>
                                            <li><a href="register.jsp log" class="log-out"><span class="icon icon-person"></span> Register</a></li>
                                                <% } else { %>
                                            <li><a href="LogoutController"></span>LOG OUT</a></li>
                                            <li><a href="update.jsp"><span class="icon icon-person"></span></a></li>
                                            <li>
                                                <a href="cart.jsp" class="site-cart">
                                                    <span class="icon icon-shopping_cart"></span>

                                                </a>
                                            </li> 
                                            <% } %>


                                            <li class="d-inline-block d-md-none ml-md-0"><a href="#" class="site-menu-toggle js-menu-toggle"><span class="icon-menu"></span></a></li>
                                        </ul>
                                    </div> 
                                </form>    
                            </div>

                        </div>
                    </div>
                </div> 
                <nav class="site-navigation text-right text-md-center" role="navigation">
                    <div class="container">
                        <ul class="site-menu js-clone-nav d-none d-md-block">
                            <li><a href="home.jsp">Home</a></li>
                            <li class="has-children">
                                <a href="shop.jsp">Shop</a>

                                <ul class="dropdown" style="list-style-type: none;">
                                    <form action="MainController" method="POST">
                                        <li><a href="SearchCategoriesController?type=glasses" class="d-flex">Glasses</a></li>
                                        <li><a href="SearchCategoriesController?type=bracelet" class="d-flex">Bracelet</a></li>
                                        <li><a href="SearchCategoriesController?type=necklace" class="d-flex">Necklace</a></li>
                                    </form>
                                </ul>
                            </li>
                            <li><a href="about.jsp">About</a></li>
                                <% if (loginUser != null) { %>
                            <li><a href="update.jsp">Account</a></li>
                                <%}%>
                        </ul>
                    </div>
                </nav>    
            </header>
            <div class="site-blocks-cover" style="background-image: url(images/homexin.jpeg); width:100%" data-aos="fade">
                <div class="container">
                    <div class="pt-5">
                        <div class="col-md-5 text-center text-md-left pt-5 pt-md-0" style = "margin-left: -140px;">
                            <h1 class="mb-2"style="color: white; padding-top: 90px;">HOT!!! Best Seller</h1>
                            <div class="intro-text text-center text-md-left">
                                <p class="mb-4"style="color: white;"> Welcome to Luxe2AM! We believe that the right accessories not only enhance your fashion sense but also express your unique personality and style. Whether you're looking for stylish sunglasses, elegant bracelets, or trendy necklaces, we have everything you need to complete your look. </p>
                                <p>
                                    <a href="shop.jsp" class="btn btn-sm btn-dark">GO TO ORDER NOW</a>
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="site-blocks-cover site-blocks-cover2" style="background-image: url(images/homexin2.png); width:100%" data-aos="fade">
                <div class="container">
                    <div class="row align-items-start align-items-md-center justify-content-end">
                        <div class="col-md-5 text-center text-md-left pt-5 pt-md-0" style="margin-right: -140px;">
                            <h1 class="mb-2">Finding Your Perfect Accessory</h1>
                            <div class="intro-text text-center text-md-left">
                                <p class="mb-4"> Welcome to Luxe2AM! We believe that the right accessories not only enhance your fashion sense but also express your unique personality and style. Whether you're looking for stylish sunglasses, elegant bracelets, or trendy necklaces, we have everything you need to complete your look. </p>
                                <a href="shop.jsp" class="btn btn-sm btn-dark">Shop Now</a>
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="site-blocks-cover site-blocks-cover3 " style="background-image: url(images/LUXE2AM.png); width:100%" data-aos="fade">
                <div class="container">
                    <div class="row align-items-start align-items-md-center justify-content-end">
                        <div class="col-md-5 text-center text-md-left pt-5 pt-md-0" style="margin-right: -140px;">
                            <h1 class="mb-2">Finding Your Perfect Accessory</h1>
                            <div class="intro-text text-center text-md-left">
                                <p class="mb-4"> Welcome to Luxe2AM! We believe that the right accessories not only enhance your fashion sense but also express your unique personality and style. Whether you're looking for stylish sunglasses, elegant bracelets, or trendy necklaces, we have everything you need to complete your look. </p>
                                <a href="shop.jsp" class="btn btn-sm btn-dark">Shop Now</a>
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>


            <div class="site-section site-blocks-2">
                <div class="container">
                    <div class="row">
                        <div class="col-sm-6 col-md-6 col-lg-4 mb-4 mb-lg-0" data-aos="fade" data-aos-delay="">
                            <a class="block-2-item" href="SearchCategoriesController?brand=LV">
                                <figure class="image">
                                    <img src="images/minibanner1.png" alt="" class="img-fluid">
                                </figure>
                                <div class="text">
                                    <span class="text-uppercase">Collections</span>
                                    <h3>LV Pendant</h3>
                                </div>
                            </a>
                        </div>
                        <div class="col-sm-6 col-md-6 col-lg-4 mb-5 mb-lg-0" data-aos="fade" data-aos-delay="100">
                            <a class="block-2-item" href="SearchCategoriesController?brand=Prada">
                                <figure class="image">
                                    <img src="images/minibanner2.png" alt="" class="img-fluid">
                                </figure>
                                <div class="text">
                                    <span class="text-uppercase">Collections</span>
                                    <h3>Glasses Prada</h3>
                                </div>
                            </a>
                        </div>
                        <div class="col-sm-6 col-md-6 col-lg-4 mb-5 mb-lg-0" data-aos="fade" data-aos-delay="200">
                            <a class="block-2-item" href="SearchCategoriesController?brand=Dior">
                                <figure class="image">
                                    <img src="images/minibanner3.png" alt="" class="img-fluid">
                                </figure>
                                <div class="text">
                                    <span class="text-uppercase">Collections</span>
                                    <h3>Gucci Bracelet</h3>
                                </div>
                            </a>
                        </div>
                    </div>
                </div>
            </div>





            <footer class="site-footer bg-dark bg-dark border-top text-primary-emphasis">
                <div class="container">
                    <div class="row">
                        <div class="col-lg-6 mb-5 mb-lg-0">
                            <div class="row">
                                <div class="col-md-12">
                                    <h3 class="footer-heading mb-4">Navigations</h3>
                                </div>
                                <div class="col-md-6 col-lg-4">
                                    <ul class="list-unstyled"> 
                                        <li><a href="register.jsp">Create new account</a></li>
                                        <li><a href="login.jsp">Login</a></li>
                                        <li><a href="home.jsp">Menu</a></li>

                                    </ul>
                                </div>
                                <div class="col-md-6 col-lg-4">
                                    <ul class="list-unstyled">
                                        <li><a href="shop.jsp">Shop</a></li>

                                        <li><a href="about.jsp">About</a></li>

                                    </ul>
                                </div>

                            </div>
                        </div>
                        <div class="col-md-6 col-lg-3 mb-4 mb-lg-0">

                        </div>
                        <div class="col-md-6 col-lg-3">
                            <div class="block-5 mb-5">
                                <h3 class="footer-heading mb-4">Contact Info</h3>
                                <ul class="list-unstyled">
                                    <li class="address">FPT University</li>
                                    <li class="phone"><a href="tel://1234567">+84 335 247 117</a></li>
                                    <li class="email">youngltc@gmail.com</li>
                                </ul>
                            </div>


                        </div>
                    </div>

                </div>
            </footer>
        </div>

        <script src="js/jquery-3.3.1.min.js"></script>
        <script src="js/jquery-ui.js"></script>
        <script src="js/popper.min.js"></script>
        <script src="js/bootstrap.min.js"></script>
        <script src="js/owl.carousel.min.js"></script>
        <script src="js/jquery.magnific-popup.min.js"></script>
        <script src="js/aos.js"></script>

        <script src="js/main.js"></script>

    </body>
</html>