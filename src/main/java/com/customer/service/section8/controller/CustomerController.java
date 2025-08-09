package com.customer.service.section8.controller;

import com.customer.service.section8.request.CustomerRequest;
import com.customer.service.section8.response.ApiResponse;
import com.customer.service.section8.response.CustomerResponse;
import com.customer.service.section8.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CustomerController handles all incoming HTTP requests related to customer operations.
 * It maps each endpoint to a specific service method to perform business logic.
 */
@RestController
@RequestMapping("/api/customer/v1")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    /**
     * Create a new customer.
     * Endpoint: POST /api/customer/v1/create
     *
     * @param request - Request body containing customer details
     * @return Created customer response
     */
    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createCustomer(@RequestBody CustomerRequest request) {
        CustomerResponse response = customerService.createCustomer(request);
        return ResponseEntity.ok(ApiResponse.builder()
                .code(HttpStatus.CREATED.value())
                .message(HttpStatus.CREATED.name())
                .data(response)
                .build()
        );
    }

    /**
     * Get all customer records.
     * Endpoint: GET /api/customer/v1/getAllData
     *
     * @return List of all customers
     */
    @GetMapping("/getAllData")
    public ResponseEntity<ApiResponse> getAllCustomers() {
        List<CustomerResponse> response = customerService.getAllCustomersData();
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .code(HttpStatus.OK.value())
                        .message(HttpStatus.OK.name())
                        .data(response)
                        .build()
        );
    }

    /**
     * Get a customer by mobile number.
     * Endpoint: GET /api/customer/v1/getByMobile/{customerMobileNumber}
     *
     * @param customerMobileNumber - Customer's mobile number
     * @return Customer details matching the mobile number
     */
    @GetMapping("/getByMobile/{customerMobileNumber}")
    public ResponseEntity<ApiResponse> getByMobile(@PathVariable String customerMobileNumber) {
        CustomerResponse response = customerService.getByCustomerMobileNumber(customerMobileNumber);
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .code(HttpStatus.OK.value())
                        .message(HttpStatus.OK.name())
                        .data(response)
                        .build()
        );
    }

    /**
     * Get a customer by username.
     * Endpoint: GET /api/customer/v1/getByUserName/{userName}
     *
     * @param userName - Customer's username
     * @return Customer details matching the username
     */
    @GetMapping("/getByUserName/{userName}")
    public ResponseEntity<ApiResponse> getByUserName(@PathVariable String userName) {
        CustomerResponse response = customerService.getByCustomerName(userName);
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .code(HttpStatus.OK.value())
                        .message(HttpStatus.OK.name())
                        .data(response)
                        .build()
        );
    }

    /**
     * Get a customer by email address.
     * Endpoint: GET /getByEmailAddress/{emailAddress}
     *
     * @param emailAddress - Customer's email address
     * @return Customer details matching the email address
     */
    @GetMapping("/getByEmailAddress/{emailAddress}")
    public ResponseEntity<ApiResponse> getByEmail(@PathVariable String emailAddress) {
        CustomerResponse response = customerService.getByEmailAddress(emailAddress);
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .code(HttpStatus.OK.value())
                        .message(HttpStatus.OK.name())
                        .data(response)
                        .build()
        );
    }
    /**
     * Update an existing customer by matching mobile number.
     * Endpoint: PUT /api/customer/v1/update
     *
     * @param request - Request body with updated customer data
     * @return Updated customer response
     */
    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateCustomer(@RequestBody CustomerRequest request) {
        CustomerResponse response = customerService.updateCustomer(request);
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .code(HttpStatus.OK.value())
                        .message(HttpStatus.OK.name())
                        .data(response)
                        .build()
        );
    }

    /**
     * Softly delete a customer by setting status to INACTIVE using mobile number.
     * Endpoint: DELETE /api/customer/v1/delete/{mobileNumber}
     *
     * @param mobileNumber - Mobile number of customers to be deleted
     * @return Customer response with status updated to INACTIVE
     */
    @DeleteMapping("/delete/{mobileNumber}")
    public ResponseEntity<ApiResponse> deleteCustomer(@PathVariable String mobileNumber) {
        CustomerResponse response = customerService.deleteCustomer(mobileNumber);
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .code(HttpStatus.OK.value())
                        .message(HttpStatus.OK.name())
                        .data(response)
                        .build()
        );
    }


    /**
     * Update customer's mobile number using their ID.
     * Endpoint: PATCH /api/customer/v1/updateMobileNumber/{id}/{mobileNumber}
     *
     * @param id           - Customer ID
     * @param mobileNumber - New mobile number to be updated
     * @return Updated customer response
     */
    @PatchMapping("/updateMobileNumber/{id}/{mobileNumber}")
    public ResponseEntity<ApiResponse> updateMobileNumber(@PathVariable Long id, @PathVariable String mobileNumber) {
        CustomerResponse response = customerService.updateMobileNumber(id, mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.builder()
                        .code(HttpStatus.CREATED.value())
                        .message(HttpStatus.CREATED.name())
                        .data(response)
                        .build()
        );

    }


}