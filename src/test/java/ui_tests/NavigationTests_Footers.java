package ui_tests;

import manager.AppManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.enums.FooterMenuItem;

public class NavigationTests_Footers extends AppManager {
    @Test(groups = "smoke")
    public void iconFacebookNavigationTest(){
        Assert.assertTrue(new HomePage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_FACEBOOK,"Facebook"));
    }

    @Test(groups = "smoke")
    public void iconTelegramNavigationTest(){
        Assert.assertTrue(new HomePage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_TELEGRAM,"Telegram"));
    }

    @Test(groups = "smoke")
    public void iconVKNavigationTest(){
        Assert.assertTrue(new HomePage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_VK,"VK"));
    }

    @Test(groups = "smoke")
    public void iconInstagramNavigationTest(){
        Assert.assertTrue(new HomePage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_INSTAGRAM,"Instagram"));
    }

    @Test(groups = "smoke")
    public void iconSlackNavigationTest(){
        Assert.assertTrue(new HomePage(getDriver()).clickIconFooter
                (FooterMenuItem.ICON_SLACK,"Slack"));
    }
}
