package org.example;

public class Day5Oop {
    public static void main(String[] args) {
        BasePage page = new HomePage();
        page.open();
        System.out.println(page.isLoaded());

        BasePage login = new org.example.LoginPage();
        login.open();
    }
}

abstract class BasePage {
    private String name;                       // each page has a name

    BasePage(String name) {                    // constructor: runs when a page is created
        this.name = name;                      // save the name we were given
    }

    void open() {                              // shared by all pages
        System.out.println("Opening " + name);
    }

    abstract boolean isLoaded();               // no body: each child must write its own
}


class HomePage extends BasePage {
    HomePage() {
        super("Home");                         // send "Home" to the parent's constructor
    }

    @Override
    boolean isLoaded() {                       // Home's own version
        return true;
    }
}

class LoginPage extends BasePage{
    LoginPage(){
        super("Login");                 // send "LoginPage" to the parent's constructor
    }
    @Override
    boolean isLoaded() {                       // LoginPage's own version
        return true;
    }
}

