# UI Test Automation Framework

This is a small UI automation project built with **Java**, **Playwright**, and **TestNG**.  
The goal is to keep the setup simple and easy to follow.

## What the project includes

- Playwright for browser automation
- TestNG for running tests
- Page Object Model (POM)
- ThreadLocal browser/context setup
- Simple SLF4J logger
- Faker + dotenv for generating test data
- Basic E2E and functional tests


## Environment variables (.env)

A `.env` file is used to store sensitive data such as login credentials and payment card info.

Example `.env`:

TEST_USER_EMAIL=user@example.com
TEST_USER_PASSWORD=pass123

CARD_NAME=John Doe
CARD_NUMBER=4242424242424242
CARD_CVC=123
CARD_MONTH=12
CARD_YEAR=2030

These values are loaded using **dotenv-java** and accessed through the `Env` utility class.

Make sure to create the `.env` file in the root folder before running tests.

## How to run tests

1. Install dependencies:

mvn clean install

2. Run all tests:

mvn test

## Notes

- Browser type, base URL, and headless mode are configured in `config.properties`
- Each test runs in a clean incognito browser context
- Logging is enabled to make debugging easier
