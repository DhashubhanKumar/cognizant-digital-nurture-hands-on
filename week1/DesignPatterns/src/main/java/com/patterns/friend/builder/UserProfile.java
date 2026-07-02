package com.patterns.friend.builder;

/**
 * UserProfile class built using the Builder pattern.
 */
public class UserProfile {
    // Required fields
    private final String username;
    private final String email;

    // Optional fields
    private final String firstName;
    private final String lastName;
    private final String phone;
    private final String address;

    private UserProfile(Builder builder) {
        this.username = builder.username;
        this.email = builder.email;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.phone = builder.phone;
        this.address = builder.address;
    }

    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return "UserProfile [username=" + username + ", email=" + email + 
                ", name=" + firstName + " " + lastName + 
                ", phone=" + phone + ", address=" + address + "]";
    }

    public static class Builder {
        // Required parameters
        private final String username;
        private final String email;

        // Optional parameters
        private String firstName = "";
        private String lastName = "";
        private String phone = "";
        private String address = "";

        public Builder(String username, String email) {
            this.username = username;
            this.email = email;
        }

        public Builder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder setPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder setAddress(String address) {
            this.address = address;
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this);
        }
    }
}
