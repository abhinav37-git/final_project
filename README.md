This is a Selenium WebDriver automation project for the JPetStore application.

The project uses Page Object Model (POM) design pattern with Maven build tool.

It automates a complete e-commerce shopping flow: entering the store, logging in with Excel data, searching for products, adding items to cart, and completing checkout.

The framework supports parallel test execution across Chrome and Edge browsers using TestNG.

Configuration is externalized through properties files, making it easy to modify URLs and search terms without code changes.

Login credentials are read from Excel spreadsheets, enabling data-driven testing.

The project follows Maven standard directory structure and includes proper logging with Log4j.

All page elements are located using robust CSS selectors and XPath expressions that match the actual PetStore DOM structure.

The automation verifies successful login, payment page visibility, and order confirmation messages.

This framework can be easily integrated with CI/CD tools like Jenkins for scheduled test execution.
