package com.example.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void testSuccessfulLogin() {
        System.out.println("Sıralı Adımlar: 1. Kullanıcı adı girilir. 2. Şifre girilir. 3. Giriş butonuna basılır.");
        
        // Dummy logic: Simulate success
        boolean loginSuccessful = true;
        
        System.out.println("Başarılı giriş simüle edildi.");
        Assert.assertTrue(loginSuccessful, "Giriş başarılı olmalıydı!");
    }

    @Test
    public void testFailedLogin() {
        System.out.println("Sıralı Adımlar: 1. Yanlış kullanıcı adı girilir. 2. Şifre girilir. 3. Giriş butonuna basılır.");

        // Dummy logic: Simulate a check for failure, but the test itself passes
        boolean errorMessageDisplayed = true;
        
        System.out.println("Hatalı giriş ve hata mesajı simüle edildi.");
        Assert.assertTrue(errorMessageDisplayed, "Hata mesajı görüntülenmeliydi!");
    }
}
