package com.prabhat.identitydemo;

import com.prabhat.identitydemo.auth.SilentLoginService;

public class Main {

    public static void main(String[] args) {

        SilentLoginService silentLoginService =
                new SilentLoginService();

        silentLoginService.start();

    }

}