package org.example.day6;
/*
Bit 1: Encapsulation
Think of an ATM. You can't reach into the cash box. You use buttons, and
the machine checks your request first. In code,
keep data private and give controlled methods to use it.

Example : In automation, page objects keep locators private, and tests call methods such as login().
If a locator changes, you fix it in one place.
*/

/*
interview question: "Can you overload a method by changing only the return type?"
No, you can't overload a method by changing only the return type.

Interview answer

"No. Java identifies a method by its name and its parameter list,
which together are called the method signature. The return type isn't part of the signature.
If two methods differ only in return type, the compiler treats them as the same method and reports an error."
*/
public class Day6Framework {
    public static void main(String[] args) {
        User user = new User();
        user.setUsername("Vinayak");
        System.out.println(user.getUsername()); //Vinayak

        user.setUsername("");
        System.out.println(user.getUsername()); // guess first

        user.setPassword("abcdefg");
        System.out.println(user.getPassword()); //
        user.setPassword("abcdefgh");
        System.out.println(user.getPassword()); //
        user.setPassword("abcdefghi");
        System.out.println(user.getPassword()); //

        SearchPage page = new SearchPage();
        page.search("shoes");
        page.search("shoes", 2000);
        page.search("shoes","RedTape");

        LoginPage loginPage = new LoginPage();
        loginPage.open();
        if (loginPage.isLoaded()) {
            loginPage.login(user);
        }

    }
}
class User {

    /*
    Why user.username = "abc"; fails

    It isn't about constructors. username is private, so only code inside the User class can touch it.
    main is in a different class, even though it's in the same file.
    The error says username has private access in User.
    "Encapsulation means keeping data private and allowing access only through methods,
    so the class can check every change."
    */
    private String username;
    private String password;

    public String getUsername() {          // getter: read the value
        return username;
    }

    public void setUsername(String name) { // setter: change it, after checking
        if (!name.isEmpty()) {
            username = name;
        }
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String code) {
        if(code.length() >= 8 ){
            password = code;
        }
    }
}

    /*
    Bit 2: Overloading methods
    */
class SearchPage {
    void search(String item) {
        System.out.println("Searching " + item);
    }

    void search(String item, int maxPrice) {
        System.out.println("Searching " + item + " under " + maxPrice);
    }

    void search(String item, String brand){
        System.out.println("Searching " + item + " with Brand Name " +brand);
    }

//    int search(String item) { return 0; }
/*What makes a valid overload
Change	Valid?	Example
Number of inputs	Yes	search(String) and search(String, int)
Type of inputs	Yes	search(String) and search(int)
Order of types	Yes	search(String, int) and search(int, String)
Only the return type	No	void search(String) and int search(String)
Only the parameter names	No	search(String item) and search(String brand)
*/
}

abstract class BasePage {
    private String name;
    BasePage(String name) {
        this.name = name;
    }

    void open() {
        System.out.println("Opening " + name);
    }
    abstract boolean isLoaded();
}

class LoginPage extends BasePage{
    /*Interview line: "If the parent has only a parameterised constructor,
    the child must call it explicitly with super(...)."*/
    LoginPage()
    {
        super("Login");
    }

    @Override
    boolean isLoaded() {
        return true;
    }
    void login(User user) {
        /*
        Interview line: "Printing an object calls toString(). By default it shows the class name and hash code,
        and I can override it to show something useful."
        */
        System.out.println("Logging in as " + user.getUsername());
    }
}
