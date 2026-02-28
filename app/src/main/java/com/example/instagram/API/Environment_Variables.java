package com.example.instagram.API;

public class Environment_Variables {
        public static String ip_address = "192.168.31.252"; // 10.0.2.2 Use this for Android Emulator
        public static String port_no = "8080";

        public static final String USER_REGISTER_CONNECT_URL = "http://" + ip_address + ":" + port_no
                        + "/Instagram/RegisterServlet";
        public static final String USER_LOGIN_CONNECT_URL = "http://" + ip_address + ":" + port_no
                        + "/Instagram/LoginServlet";
        public static final String FORGOT_PASSWORD_CONNECT_URL = "http://" + ip_address + ":" + port_no
                        + "/Instagram/ForgotPasswordServlet";

        // Add RapidAPI host - Instagram Scraper Stable API
        public static final String RAPIDAPI_HOST = "instagram-scraper-stable-api.p.rapidapi.com";
}