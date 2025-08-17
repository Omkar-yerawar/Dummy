

# Scenario describing a specific case of submitting a car rental form with complete details
# Step to start the Firefox browser and open the Rent A Car form web application
# Step to enter the rental form details like name, contact number, address, travel date, duration, license number, and payment mode using a data table like below
#
# Step to select the car type from the dropdown (e.g., SUV)
# Step to click the submit button to send the form
# Step to verify and print the success message received after form submission

Feature: Car Rental Form Submission 
Scenario Outline: Submit form with rental details 
    Given open the Rent A Car form page 
    When enter rental details
        | John Doe | 9876543210 | 123 Main St | 2024-02-02 | 4 | AB1234567 | Net Banking |
    When Select car type SUV 
    Then Submit the form 
    Then Get the result 