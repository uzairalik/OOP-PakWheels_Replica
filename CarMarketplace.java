import java.util.*;

// ============================================================
// CLASS 1: Address (used in Composition with User)
// Composition: Address cannot exist without User
// ============================================================
class Address {
    private String city;
    private String province;
    private String country;
    private String postalCode;
    private String streetAddress;

    // DEFAULT CONSTRUCTOR — used when address is unknown at signup
    public Address() {
        this.city = "Unknown";
        this.province = "Unknown";
        this.country = "Pakistan";
        this.postalCode = "00000";
        this.streetAddress = "N/A";
    }

    // PARAMETERIZED CONSTRUCTOR — used when full address is provided
    public Address(String city, String province, String country, String postalCode, String streetAddress) {
        this.city = city;
        this.province = province;
        this.country = country;
        this.postalCode = postalCode;
        this.streetAddress = streetAddress;
    }

    // COPY CONSTRUCTOR — used when cloning user profiles
    public Address(Address other) {
        this.city = other.city;
        this.province = other.province;
        this.country = other.country;
        this.postalCode = other.postalCode;
        this.streetAddress = other.streetAddress;
    }

    public String getCity() { return city; }
    public String getProvince() { return province; }
    public String getCountry() { return country; }
    public String getPostalCode() { return postalCode; }
    public String getStreetAddress() { return streetAddress; }

    public void setCity(String city) { this.city = city; }
    public void setProvince(String province) { this.province = province; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getFullAddress() {
        return streetAddress + ", " + city + ", " + province + ", " + country;
    }

    public void displayAddress() {
        System.out.println("  Address: " + getFullAddress());
    }

    public boolean isInCity(String targetCity) {
        return this.city.equalsIgnoreCase(targetCity);
    }

    public void updateAddress(String city, String province, String postalCode) {
        this.city = city;
        this.province = province;
        this.postalCode = postalCode;
    }
}


// ============================================================
// CLASS 2: User (Abstract Base — Polymorphism)
// ============================================================
abstract class User {
    private String userId;
    private String name;
    private String email;
    private String phoneNumber;
    private Address address;        // COMPOSITION: User owns Address

    // STATIC MEMBER — tracks total registered users across all instances
    // Made static because it's a class-level counter, not per-object
    private static int totalUsers = 0;

    // CONSTANT — platform name never changes, shared across all users
    protected static final String PLATFORM_NAME = "PakWheels Clone";

    // DEFAULT CONSTRUCTOR
    public User() {
        this.userId = "USR-000";
        this.name = "Guest";
        this.email = "guest@example.com";
        this.phoneNumber = "0000000000";
        this.address = new Address();   // Composition: address created with user
        totalUsers++;
    }

    // PARAMETERIZED CONSTRUCTOR
    public User(String userId, String name, String email, String phoneNumber, Address address) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = new Address(address);  // deep copy for composition
        totalUsers++;
    }

    // COPY CONSTRUCTOR — used when duplicating user accounts
    public User(User other) {
        this.userId = other.userId + "_copy";
        this.name = other.name;
        this.email = other.email;
        this.phoneNumber = other.phoneNumber;
        this.address = new Address(other.address);
        totalUsers++;
    }

    // STATIC METHOD — can be called without creating an object
    public static int getTotalUsers() { return totalUsers; }
    public static void resetUserCount() { totalUsers = 0; }

    // Getters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public Address getAddress() { return address; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhoneNumber(String phone) { this.phoneNumber = phone; }
    public void setAddress(Address address) { this.address = new Address(address); }

    // CONSTANT FUNCTION — does not modify any state (logically const)
    public final String getProfileSummary() {
        return "[" + userId + "] " + name + " | " + email + " | " + phoneNumber;
    }

    public void displayProfile() {
        System.out.println("=== User Profile ===");
        System.out.println("  " + getProfileSummary());
        address.displayAddress();
    }

    // Abstract methods — POLYMORPHISM
    public abstract String getRole();
    public abstract void showDashboard();
}


// ============================================================
// CLASS 3: Seller (extends User)
// ============================================================
class Seller extends User {
    private String sellerRating;
    private int totalListings;
    private boolean isVerified;
    private String businessName;
    private String memberSince;

    // STATIC — tracks total sellers on platform
    private static int totalSellers = 0;

    // DEFAULT CONSTRUCTOR
    public Seller() {
        super();
        this.sellerRating = "0.0";
        this.totalListings = 0;
        this.isVerified = false;
        this.businessName = "Individual";
        this.memberSince = "2024";
        totalSellers++;
    }

    // PARAMETERIZED CONSTRUCTOR
    public Seller(String userId, String name, String email, String phone,
                  Address address, String businessName, String memberSince) {
        super(userId, name, email, phone, address);
        this.sellerRating = "5.0";
        this.totalListings = 0;
        this.isVerified = false;
        this.businessName = businessName;
        this.memberSince = memberSince;
        totalSellers++;
    }

    // COPY CONSTRUCTOR
    public Seller(Seller other) {
        super(other);
        this.sellerRating = other.sellerRating;
        this.totalListings = other.totalListings;
        this.isVerified = other.isVerified;
        this.businessName = other.businessName;
        this.memberSince = other.memberSince;
        totalSellers++;
    }

    public static int getTotalSellers() { return totalSellers; }

    public String getSellerRating() { return sellerRating; }
    public int getTotalListings() { return totalListings; }
    public boolean isVerified() { return isVerified; }
    public String getBusinessName() { return businessName; }
    public String getMemberSince() { return memberSince; }

    public void setSellerRating(String rating) { this.sellerRating = rating; }
    public void setVerified(boolean verified) { this.isVerified = verified; }
    public void setBusinessName(String name) { this.businessName = name; }

    public void incrementListings() { totalListings++; }
    public void decrementListings() { if (totalListings > 0) totalListings--; }

    public void verify() {
        this.isVerified = true;
        System.out.println("Seller " + getName() + " has been verified.");
    }

    public final String getSellerBadge() {
        return isVerified ? "[VERIFIED] " + businessName : "[UNVERIFIED] " + businessName;
    }

    @Override
    public String getRole() { return "Seller"; }

    @Override
    public void showDashboard() {
        System.out.println("=== Seller Dashboard ===");
        System.out.println("  Name: " + getName());
        System.out.println("  Business: " + getSellerBadge());
        System.out.println("  Rating: " + sellerRating);
        System.out.println("  Total Listings: " + totalListings);
        System.out.println("  Member Since: " + memberSince);
    }
}


// ============================================================
// CLASS 4: Buyer (extends User)
// ============================================================
class Buyer extends User {
    private String[] favoriteListingIds;   // ARRAY OF OBJECTS concept (IDs)
    private int favoriteCount;
    private String preferredCity;
    private double maxBudget;
    private String searchHistory;

    private static final int MAX_FAVORITES = 20;  // CONSTANT

    // DEFAULT CONSTRUCTOR
    public Buyer() {
        super();
        this.favoriteListingIds = new String[MAX_FAVORITES];
        this.favoriteCount = 0;
        this.preferredCity = "Karachi";
        this.maxBudget = 0;
        this.searchHistory = "";
    }

    // PARAMETERIZED CONSTRUCTOR
    public Buyer(String userId, String name, String email, String phone,
                 Address address, String preferredCity, double maxBudget) {
        super(userId, name, email, phone, address);
        this.favoriteListingIds = new String[MAX_FAVORITES];
        this.favoriteCount = 0;
        this.preferredCity = preferredCity;
        this.maxBudget = maxBudget;
        this.searchHistory = "";
    }

    // COPY CONSTRUCTOR
    public Buyer(Buyer other) {
        super(other);
        this.favoriteListingIds = Arrays.copyOf(other.favoriteListingIds, MAX_FAVORITES);
        this.favoriteCount = other.favoriteCount;
        this.preferredCity = other.preferredCity;
        this.maxBudget = other.maxBudget;
        this.searchHistory = other.searchHistory;
    }

    public String getPreferredCity() { return preferredCity; }
    public double getMaxBudget() { return maxBudget; }
    public int getFavoriteCount() { return favoriteCount; }

    public void setPreferredCity(String city) { this.preferredCity = city; }
    public void setMaxBudget(double budget) { this.maxBudget = budget; }

    public boolean saveFavorite(String listingId) {
        if (favoriteCount >= MAX_FAVORITES) {
            System.out.println("Favorites list is full!");
            return false;
        }
        for (int i = 0; i < favoriteCount; i++) {
            if (favoriteListingIds[i].equals(listingId)) {
                System.out.println("Already in favorites.");
                return false;
            }
        }
        favoriteListingIds[favoriteCount++] = listingId;
        System.out.println("Listing " + listingId + " saved to favorites!");
        return true;
    }

    public boolean removeFavorite(String listingId) {
        for (int i = 0; i < favoriteCount; i++) {
            if (favoriteListingIds[i].equals(listingId)) {
                favoriteListingIds[i] = favoriteListingIds[--favoriteCount];
                favoriteListingIds[favoriteCount] = null;
                System.out.println("Removed from favorites.");
                return true;
            }
        }
        System.out.println("Listing not found in favorites.");
        return false;
    }

    public void displayFavorites() {
        System.out.println("=== Favorites for " + getName() + " ===");
        if (favoriteCount == 0) { System.out.println("  No favorites saved."); return; }
        for (int i = 0; i < favoriteCount; i++) {
            System.out.println("  " + (i + 1) + ". Listing ID: " + favoriteListingIds[i]);
        }
    }

    public void addToSearchHistory(String query) {
        searchHistory += (searchHistory.isEmpty() ? "" : " | ") + query;
    }

    @Override
    public String getRole() { return "Buyer"; }

    @Override
    public void showDashboard() {
        System.out.println("=== Buyer Dashboard ===");
        System.out.println("  Name: " + getName());
        System.out.println("  Preferred City: " + preferredCity);
        System.out.println("  Max Budget: PKR " + String.format("%,.0f", maxBudget));
        System.out.println("  Favorites Saved: " + favoriteCount + "/" + MAX_FAVORITES);
        System.out.println("  Search History: " + (searchHistory.isEmpty() ? "None" : searchHistory));
    }
}


// ============================================================
// CLASS 5: Admin (extends User)
// ============================================================
class Admin extends User {
    private String adminLevel;
    private int approvedCount;
    private int removedCount;
    private boolean isSuperAdmin;
    private String department;

    // CONSTANT — admin access code (never changes)
    private static final String ADMIN_ACCESS_CODE = "ADMIN_2024_SECURE";

    // DEFAULT CONSTRUCTOR
    public Admin() {
        super();
        this.adminLevel = "Junior";
        this.approvedCount = 0;
        this.removedCount = 0;
        this.isSuperAdmin = false;
        this.department = "General";
    }

    // PARAMETERIZED CONSTRUCTOR
    public Admin(String userId, String name, String email, String phone,
                 Address address, String adminLevel, String department) {
        super(userId, name, email, phone, address);
        this.adminLevel = adminLevel;
        this.approvedCount = 0;
        this.removedCount = 0;
        this.isSuperAdmin = adminLevel.equals("Super");
        this.department = department;
    }

    public String getAdminLevel() { return adminLevel; }
    public int getApprovedCount() { return approvedCount; }
    public int getRemovedCount() { return removedCount; }
    public boolean isSuperAdmin() { return isSuperAdmin; }

    public void setAdminLevel(String level) { this.adminLevel = level; }
    public void setDepartment(String dept) { this.department = dept; }

    public void approveListing(Listing listing) {
        listing.setStatus("Approved");
        approvedCount++;
        System.out.println("Admin " + getName() + " approved listing: " + listing.getListingId());
    }

    public void removeListing(Listing listing, String reason) {
        listing.setStatus("Removed");
        removedCount++;
        System.out.println("Admin " + getName() + " removed listing " +
                listing.getListingId() + ". Reason: " + reason);
    }

    public void verifyUser(User user) {
        if (user instanceof Seller) {
            ((Seller) user).verify();
        }
    }

    public final String getAdminStats() {
        return "Approved: " + approvedCount + " | Removed: " + removedCount;
    }

    @Override
    public String getRole() { return "Admin [" + adminLevel + "]"; }

    @Override
    public void showDashboard() {
        System.out.println("=== Admin Dashboard ===");
        System.out.println("  Name: " + getName() + " | Dept: " + department);
        System.out.println("  Level: " + adminLevel + (isSuperAdmin ? " (SUPER)" : ""));
        System.out.println("  Stats: " + getAdminStats());
    }
}


// ============================================================
// CLASS 6: VehicleSpec (used in Composition with Listing)
// Composition: VehicleSpec is part of Listing — cannot exist independently
// ============================================================
class VehicleSpec {
    private final String engineType;        // CONSTANT MEMBER — set once
    private int engineCapacityCC;
    private String transmission;
    private String fuelType;
    private int horsepower;
    private String bodyType;

    // DEFAULT CONSTRUCTOR
    public VehicleSpec() {
        this.engineType = "Petrol";
        this.engineCapacityCC = 1000;
        this.transmission = "Manual";
        this.fuelType = "Petrol";
        this.horsepower = 70;
        this.bodyType = "Sedan";
    }

    // PARAMETERIZED CONSTRUCTOR
    public VehicleSpec(String engineType, int engineCapacityCC, String transmission,
                       String fuelType, int horsepower, String bodyType) {
        this.engineType = engineType;
        this.engineCapacityCC = engineCapacityCC;
        this.transmission = transmission;
        this.fuelType = fuelType;
        this.horsepower = horsepower;
        this.bodyType = bodyType;
    }

    // COPY CONSTRUCTOR
    public VehicleSpec(VehicleSpec other) {
        this.engineType = other.engineType;
        this.engineCapacityCC = other.engineCapacityCC;
        this.transmission = other.transmission;
        this.fuelType = other.fuelType;
        this.horsepower = other.horsepower;
        this.bodyType = other.bodyType;
    }

    public String getEngineType() { return engineType; }
    public int getEngineCapacityCC() { return engineCapacityCC; }
    public String getTransmission() { return transmission; }
    public String getFuelType() { return fuelType; }
    public int getHorsepower() { return horsepower; }
    public String getBodyType() { return bodyType; }

    public void setTransmission(String t) { this.transmission = t; }
    public void setFuelType(String f) { this.fuelType = f; }
    public void setHorsepower(int hp) { this.horsepower = hp; }
    public void setBodyType(String b) { this.bodyType = b; }

    public final String getSpecSummary() {
        return engineCapacityCC + "cc | " + transmission + " | " + fuelType + " | " + horsepower + "hp | " + bodyType;
    }

    public boolean isAutomatic() { return transmission.equalsIgnoreCase("Automatic"); }

    public void displaySpecs() {
        System.out.println("  Engine: " + engineType + " " + engineCapacityCC + "cc");
        System.out.println("  Transmission: " + transmission);
        System.out.println("  Fuel: " + fuelType);
        System.out.println("  Power: " + horsepower + " HP");
        System.out.println("  Body: " + bodyType);
    }

    public boolean matchesFuelType(String type) {
        return this.fuelType.equalsIgnoreCase(type);
    }
}


// ============================================================
// CLASS 7: Listing
// Composition with VehicleSpec, Aggregation with Seller
// ============================================================
class Listing {
    private String listingId;
    private String brand;
    private String model;
    private int year;
    private double price;
    private int mileage;
    private String status;           // Pending / Approved / Removed
    private VehicleSpec spec;        // COMPOSITION: Listing owns VehicleSpec
    private Seller seller;           // AGGREGATION: Seller exists independently
    private String location;
    private String color;
    private String description;

    // STATIC — total listings ever created
    private static int totalListings = 0;
    private static int activeListings = 0;

    // CONSTANT
    private static final int MAX_DESCRIPTION_LENGTH = 500;

    // DEFAULT CONSTRUCTOR
    public Listing() {
        this.listingId = "LST-000";
        this.brand = "Unknown";
        this.model = "Unknown";
        this.year = 2020;
        this.price = 0;
        this.mileage = 0;
        this.status = "Pending";
        this.spec = new VehicleSpec();   // Composition
        this.seller = null;
        this.location = "N/A";
        this.color = "White";
        this.description = "";
        totalListings++;
    }

    // PARAMETERIZED CONSTRUCTOR
    public Listing(String listingId, String brand, String model, int year,
                   double price, int mileage, VehicleSpec spec,
                   Seller seller, String location, String color, String description) {
        this.listingId = listingId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.mileage = mileage;
        this.status = "Pending";
        this.spec = new VehicleSpec(spec);  // deep copy (composition)
        this.seller = seller;               // aggregation (reference)
        this.location = location;
        this.color = color;
        this.description = description.length() > MAX_DESCRIPTION_LENGTH
                ? description.substring(0, MAX_DESCRIPTION_LENGTH) : description;
        totalListings++;
    }

    // COPY CONSTRUCTOR
    public Listing(Listing other) {
        this.listingId = other.listingId + "_copy";
        this.brand = other.brand;
        this.model = other.model;
        this.year = other.year;
        this.price = other.price;
        this.mileage = other.mileage;
        this.status = "Pending";
        this.spec = new VehicleSpec(other.spec);
        this.seller = other.seller;  // aggregation: same seller reference
        this.location = other.location;
        this.color = other.color;
        this.description = other.description;
        totalListings++;
    }

    public static int getTotalListings() { return totalListings; }
    public static int getActiveListings() { return activeListings; }
    public static void incrementActive() { activeListings++; }
    public static void decrementActive() { if (activeListings > 0) activeListings--; }

    // Getters
    public String getListingId() { return listingId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getPrice() { return price; }
    public int getMileage() { return mileage; }
    public String getStatus() { return status; }
    public VehicleSpec getSpec() { return spec; }
    public Seller getSeller() { return seller; }
    public String getLocation() { return location; }
    public String getColor() { return color; }
    public String getDescription() { return description; }

    // Setters
    public void setPrice(double price) { this.price = price; }
    public void setMileage(int mileage) { this.mileage = mileage; }
    public void setStatus(String status) {
        if (this.status.equals("Approved") && !status.equals("Approved")) decrementActive();
        if (!this.status.equals("Approved") && status.equals("Approved")) incrementActive();
        this.status = status;
    }
    public void setDescription(String desc) { this.description = desc; }
    public void setColor(String color) { this.color = color; }
    public void setLocation(String location) { this.location = location; }

    public final String getListingSummary() {
        return listingId + " | " + year + " " + brand + " " + model +
                " | PKR " + String.format("%,.0f", price) +
                " | " + mileage + " km | " + status;
    }

    public void displayListing() {
        System.out.println("=== Listing: " + listingId + " ===");
        System.out.println("  Vehicle: " + year + " " + brand + " " + model + " (" + color + ")");
        System.out.println("  Price: PKR " + String.format("%,.0f", price));
        System.out.println("  Mileage: " + mileage + " km");
        System.out.println("  Location: " + location);
        System.out.println("  Status: " + status);
        spec.displaySpecs();
        if (seller != null)
            System.out.println("  Seller: " + seller.getName() + " [" + seller.getSellerBadge() + "]");
        System.out.println("  Description: " + description);
    }

    public boolean matchesBrand(String b) { return brand.equalsIgnoreCase(b); }
    public boolean matchesModel(String m) { return model.equalsIgnoreCase(m); }
    public boolean isInPriceRange(double min, double max) { return price >= min && price <= max; }
    public boolean isInYearRange(int min, int max) { return year >= min && year <= max; }
    public boolean isInMileageRange(int min, int max) { return mileage >= min && mileage <= max; }
    public boolean isApproved() { return status.equals("Approved"); }
}


// ============================================================
// CLASS 8: Message (Aggregation with Buyer and Seller)
// Aggregation: Buyer and Seller exist independently of Message
// ============================================================
class Message {
    private String messageId;
    private Buyer sender;         // AGGREGATION
    private Seller receiver;      // AGGREGATION
    private String content;
    private String timestamp;
    private boolean isRead;

    private static int totalMessages = 0;

    // DEFAULT CONSTRUCTOR
    public Message() {
        this.messageId = "MSG-000";
        this.sender = null;
        this.receiver = null;
        this.content = "";
        this.timestamp = "2024-01-01";
        this.isRead = false;
        totalMessages++;
    }

    // PARAMETERIZED CONSTRUCTOR
    public Message(String messageId, Buyer sender, Seller receiver,
                   String content, String timestamp) {
        this.messageId = messageId;
        this.sender = sender;       // aggregation: reference only
        this.receiver = receiver;   // aggregation: reference only
        this.content = content;
        this.timestamp = timestamp;
        this.isRead = false;
        totalMessages++;
    }

    public static int getTotalMessages() { return totalMessages; }

    public String getMessageId() { return messageId; }
    public Buyer getSender() { return sender; }
    public Seller getReceiver() { return receiver; }
    public String getContent() { return content; }
    public String getTimestamp() { return timestamp; }
    public boolean isRead() { return isRead; }

    public void setContent(String content) { this.content = content; }
    public void markAsRead() {
        this.isRead = true;
        System.out.println("Message " + messageId + " marked as read.");
    }

    public void displayMessage() {
        System.out.println("=== Message " + messageId + " ===");
        System.out.println("  From: " + (sender != null ? sender.getName() : "Unknown"));
        System.out.println("  To:   " + (receiver != null ? receiver.getName() : "Unknown"));
        System.out.println("  Time: " + timestamp);
        System.out.println("  Read: " + (isRead ? "Yes" : "No"));
        System.out.println("  Content: " + content);
    }

    public String getPreview() {
        return content.length() > 50 ? content.substring(0, 50) + "..." : content;
    }

    public boolean involvesSeller(String sellerId) {
        return receiver != null && receiver.getUserId().equals(sellerId);
    }
}


// ============================================================
// CLASS 9: SearchFilter
// ============================================================
class SearchFilter {
    private String brand;
    private String model;
    private double minPrice;
    private double maxPrice;
    private int minYear;
    private int maxYear;
    private int maxMileage;
    private String city;
    private String fuelType;
    private String transmission;

    // DEFAULT CONSTRUCTOR — no filters (returns all)
    public SearchFilter() {
        this.brand = "";
        this.model = "";
        this.minPrice = 0;
        this.maxPrice = Double.MAX_VALUE;
        this.minYear = 1990;
        this.maxYear = 2025;
        this.maxMileage = Integer.MAX_VALUE;
        this.city = "";
        this.fuelType = "";
        this.transmission = "";
    }

    // PARAMETERIZED CONSTRUCTOR — specific search
    public SearchFilter(String brand, String model, double minPrice, double maxPrice,
                        int minYear, int maxYear, int maxMileage, String city) {
        this.brand = brand;
        this.model = model;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.minYear = minYear;
        this.maxYear = maxYear;
        this.maxMileage = maxMileage;
        this.city = city;
        this.fuelType = "";
        this.transmission = "";
    }

    // COPY CONSTRUCTOR — reuse previous search filters
    public SearchFilter(SearchFilter other) {
        this.brand = other.brand;
        this.model = other.model;
        this.minPrice = other.minPrice;
        this.maxPrice = other.maxPrice;
        this.minYear = other.minYear;
        this.maxYear = other.maxYear;
        this.maxMileage = other.maxMileage;
        this.city = other.city;
        this.fuelType = other.fuelType;
        this.transmission = other.transmission;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getMinPrice() { return minPrice; }
    public double getMaxPrice() { return maxPrice; }
    public int getMinYear() { return minYear; }
    public int getMaxYear() { return maxYear; }
    public int getMaxMileage() { return maxMileage; }
    public String getCity() { return city; }
    public String getFuelType() { return fuelType; }
    public String getTransmission() { return transmission; }

    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setMinPrice(double p) { this.minPrice = p; }
    public void setMaxPrice(double p) { this.maxPrice = p; }
    public void setMinYear(int y) { this.minYear = y; }
    public void setMaxYear(int y) { this.maxYear = y; }
    public void setMaxMileage(int m) { this.maxMileage = m; }
    public void setCity(String city) { this.city = city; }
    public void setFuelType(String f) { this.fuelType = f; }
    public void setTransmission(String t) { this.transmission = t; }

    // CONSTANT FUNCTION
    public final boolean matches(Listing listing) {
        if (!brand.isEmpty() && !listing.matchesBrand(brand)) return false;
        if (!model.isEmpty() && !listing.matchesModel(model)) return false;
        if (!listing.isInPriceRange(minPrice, maxPrice)) return false;
        if (!listing.isInYearRange(minYear, maxYear)) return false;
        if (listing.getMileage() > maxMileage) return false;
        if (!city.isEmpty() && !listing.getLocation().toLowerCase().contains(city.toLowerCase())) return false;
        if (!fuelType.isEmpty() && !listing.getSpec().matchesFuelType(fuelType)) return false;
        return true;
    }

    public void displayFilter() {
        System.out.println("=== Active Search Filters ===");
        if (!brand.isEmpty()) System.out.println("  Brand: " + brand);
        if (!model.isEmpty()) System.out.println("  Model: " + model);
        System.out.println("  Price: PKR " + String.format("%,.0f", minPrice) + " - " + String.format("%,.0f", maxPrice));
        System.out.println("  Year: " + minYear + " - " + maxYear);
        System.out.println("  Max Mileage: " + maxMileage + " km");
        if (!city.isEmpty()) System.out.println("  City: " + city);
    }

    public void resetFilters() {
        brand = ""; model = ""; minPrice = 0; maxPrice = Double.MAX_VALUE;
        minYear = 1990; maxYear = 2025; maxMileage = Integer.MAX_VALUE;
        city = ""; fuelType = ""; transmission = "";
        System.out.println("All filters reset.");
    }
}


// ============================================================
// CLASS 10: Marketplace (Main System)
// Uses Array of Objects for Listings and Messages
// ============================================================
class Marketplace {
    private static final int MAX_LISTINGS = 100;  // CONSTANT
    private static final int MAX_MESSAGES = 200;  // CONSTANT

    private Listing[] listings;   // ARRAY OF OBJECTS
    private Message[] messages;   // ARRAY OF OBJECTS
    private int listingCount;
    private int messageCount;

    private static final String VERSION = "1.0.0";   // CONSTANT
    private static int totalSearches = 0;             // STATIC

    // DEFAULT CONSTRUCTOR
    public Marketplace() {
        listings = new Listing[MAX_LISTINGS];
        messages = new Message[MAX_MESSAGES];
        listingCount = 0;
        messageCount = 0;
    }

    public static String getVersion() { return VERSION; }
    public static int getTotalSearches() { return totalSearches; }

    // ---- LISTING MANAGEMENT ----

    public boolean addListing(Listing listing) {
        if (listingCount >= MAX_LISTINGS) {
            System.out.println("Marketplace is full. Cannot add more listings.");
            return false;
        }
        listings[listingCount++] = listing;
        listing.getSeller().incrementListings();
        System.out.println("Listing added successfully: " + listing.getListingId());
        return true;
    }

    public boolean updateListing(String listingId, double newPrice, String newDescription) {
        for (int i = 0; i < listingCount; i++) {
            if (listings[i].getListingId().equals(listingId)) {
                listings[i].setPrice(newPrice);
                listings[i].setDescription(newDescription);
                System.out.println("Listing " + listingId + " updated successfully.");
                return true;
            }
        }
        System.out.println("Listing not found: " + listingId);
        return false;
    }

    public boolean deleteListing(String listingId) {
        for (int i = 0; i < listingCount; i++) {
            if (listings[i].getListingId().equals(listingId)) {
                if (listings[i].isApproved()) Listing.decrementActive();
                listings[i].getSeller().decrementListings();
                listings[i] = listings[--listingCount];
                listings[listingCount] = null;
                System.out.println("Listing " + listingId + " deleted.");
                return true;
            }
        }
        System.out.println("Listing not found: " + listingId);
        return false;
    }

    public Listing findListingById(String listingId) {
        for (int i = 0; i < listingCount; i++) {
            if (listings[i].getListingId().equals(listingId)) return listings[i];
        }
        return null;
    }

    // ---- SEARCH & FILTER ----

    public Listing[] searchListings(SearchFilter filter) {
        totalSearches++;
        Listing[] results = new Listing[listingCount];
        int count = 0;
        for (int i = 0; i < listingCount; i++) {
            if (listings[i].isApproved() && filter.matches(listings[i])) {
                results[count++] = listings[i];
            }
        }
        return Arrays.copyOf(results, count);
    }

    public void displaySearchResults(Listing[] results) {
        if (results.length == 0) {
            System.out.println("No listings found matching your criteria.");
            return;
        }
        System.out.println("=== Search Results (" + results.length + " found) ===");
        for (Listing l : results) {
            System.out.println("  " + l.getListingSummary());
        }
    }

    // ---- MESSAGING ----

    public boolean sendMessage(Message message) {
        if (messageCount >= MAX_MESSAGES) {
            System.out.println("Message box full.");
            return false;
        }
        messages[messageCount++] = message;
        System.out.println("Message sent from " + message.getSender().getName() +
                " to " + message.getReceiver().getName());
        return true;
    }

    public void displayAllMessages() {
        System.out.println("=== All Messages (" + messageCount + ") ===");
        for (int i = 0; i < messageCount; i++) messages[i].displayMessage();
    }

    // ---- DISPLAY ----

    public void displayAllListings() {
        System.out.println("=== All Listings (" + listingCount + ") ===");
        if (listingCount == 0) { System.out.println("  No listings available."); return; }
        for (int i = 0; i < listingCount; i++) System.out.println("  " + listings[i].getListingSummary());
    }

    public void displayApprovedListings() {
        System.out.println("=== Approved Listings ===");
        boolean found = false;
        for (int i = 0; i < listingCount; i++) {
            if (listings[i].isApproved()) {
                System.out.println("  " + listings[i].getListingSummary());
                found = true;
            }
        }
        if (!found) System.out.println("  No approved listings.");
    }

    public void displayStats() {
        System.out.println("=== Marketplace Stats ===");
        System.out.println("  Version: " + VERSION);
        System.out.println("  Total Listings Created: " + Listing.getTotalListings());
        System.out.println("  Active Listings: " + listingCount);
        System.out.println("  Approved Listings: " + Listing.getActiveListings());
        System.out.println("  Total Messages: " + messageCount);
        System.out.println("  Total Searches: " + totalSearches);
        System.out.println("  Total Users Registered: " + User.getTotalUsers());
        System.out.println("  Total Sellers: " + Seller.getTotalSellers());
    }
}


// ============================================================
// MAIN CLASS — Demonstration
// ============================================================
public class CarMarketplace {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║     PakWheels Clone — Car Marketplace v" + Marketplace.getVersion() + "  ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");

        // --- Create Marketplace ---
        Marketplace marketplace = new Marketplace();

        // --- Create Addresses (Composition with Users) ---
        Address addr1 = new Address("Karachi", "Sindh", "Pakistan", "74000", "Block 5, Clifton");
        Address addr2 = new Address("Lahore",  "Punjab", "Pakistan", "54000", "Gulberg III");
        Address addr3 = new Address("Islamabad", "ICT", "Pakistan", "44000", "F-8 Markaz");

        // --- Create Sellers ---
        Seller seller1 = new Seller("S001", "Ahmed Raza", "ahmed@mail.com", "0311-1234567",
                addr1, "Ahmed Motors", "2019");
        Seller seller2 = new Seller("S002", "Bilal Autos", "bilal@mail.com", "0322-9876543",
                addr2, "Bilal Auto House", "2021");

        // --- Create Buyers ---
        Buyer buyer1 = new Buyer("B001", "Sara Khan", "sara@mail.com", "0333-1111111",
                addr2, "Lahore", 3_000_000);
        Buyer buyer2 = new Buyer("B002", "Usman Ali", "usman@mail.com", "0344-2222222",
                addr3, "Islamabad", 5_000_000);

        // --- Create Admin ---
        Admin admin = new Admin("A001", "Admin One", "admin@pakwheels.com", "0300-0000000",
                addr3, "Senior", "Listings");

        // --- Create VehicleSpecs (Composition inside Listing) ---
        VehicleSpec spec1 = new VehicleSpec("Petrol", 1300, "Manual", "Petrol", 85, "Hatchback");
        VehicleSpec spec2 = new VehicleSpec("Petrol", 1800, "Automatic", "Petrol", 130, "Sedan");
        VehicleSpec spec3 = new VehicleSpec("Diesel", 2500, "Manual", "Diesel", 150, "SUV");

        // --- Create Listings ---
        Listing l1 = new Listing("LST-001", "Suzuki", "Alto",  2022, 1_500_000, 25000,
                spec1, seller1, "Karachi", "Red",
                "Well maintained, first owner, no accidents.");

        Listing l2 = new Listing("LST-002", "Toyota", "Corolla", 2021, 3_200_000, 40000,
                spec2, seller1, "Karachi", "White",
                "Company maintained, full service history.");

        Listing l3 = new Listing("LST-003", "Honda", "BR-V", 2020, 4_500_000, 60000,
                spec3, seller2, "Lahore", "Black",
                "7-seater SUV. Imported. Excellent condition.");

        Listing l4 = new Listing("LST-004", "Suzuki", "Cultus", 2023, 2_100_000, 10000,
                spec1, seller2, "Lahore", "Silver",
                "Brand new condition. Urgent sale.");

        // --- Add Listings to Marketplace ---
        System.out.println("--- Adding Listings ---");
        marketplace.addListing(l1);
        marketplace.addListing(l2);
        marketplace.addListing(l3);
        marketplace.addListing(l4);

        // --- Admin Approves Listings ---
        System.out.println("\n--- Admin Approving Listings ---");
        admin.approveListing(l1);
        admin.approveListing(l2);
        admin.approveListing(l3);
        // l4 stays Pending

        // --- Display All Listings ---
        System.out.println("\n");
        marketplace.displayAllListings();

        // --- Search & Filter ---
        System.out.println("\n--- Search: Suzuki under PKR 2M in Karachi ---");
        SearchFilter filter1 = new SearchFilter("Suzuki", "", 0, 2_000_000, 2020, 2025, 50000, "Karachi");
        buyer1.addToSearchHistory("Suzuki under 2M in Karachi");
        Listing[] results1 = marketplace.searchListings(filter1);
        marketplace.displaySearchResults(results1);

        System.out.println("\n--- Search: All Approved Listings ---");
        SearchFilter filterAll = new SearchFilter();
        Listing[] resultsAll = marketplace.searchListings(filterAll);
        marketplace.displaySearchResults(resultsAll);

        System.out.println("\n--- Search: Toyota between 2020-2022 ---");
        SearchFilter filter2 = new SearchFilter("Toyota", "", 0, Double.MAX_VALUE, 2020, 2022, Integer.MAX_VALUE, "");
        buyer2.addToSearchHistory("Toyota 2020-2022");
        Listing[] results2 = marketplace.searchListings(filter2);
        marketplace.displaySearchResults(results2);

        // --- Buyer saves favorites ---
        System.out.println("\n--- Buyer Saving Favorites ---");
        buyer1.saveFavorite("LST-001");
        buyer1.saveFavorite("LST-002");
        buyer1.saveFavorite("LST-001");  // duplicate test
        buyer2.saveFavorite("LST-003");

        // --- Buyer sends messages to Seller ---
        System.out.println("\n--- Buyer Sending Messages ---");
        Message msg1 = new Message("MSG-001", buyer1, seller1,
                "Hi, is the Alto still available? Can we negotiate the price?", "2024-03-01 10:30");
        Message msg2 = new Message("MSG-002", buyer2, seller2,
                "Interested in the BR-V. What is the final price?", "2024-03-01 11:00");
        Message msg3 = new Message("MSG-003", buyer1, seller1,
                "Can I come for a test drive tomorrow?", "2024-03-01 12:00");

        marketplace.sendMessage(msg1);
        marketplace.sendMessage(msg2);
        marketplace.sendMessage(msg3);

        // --- Update a listing ---
        System.out.println("\n--- Updating Listing LST-002 ---");
        marketplace.updateListing("LST-002", 3_100_000, "Price reduced! Urgent sale. Full service history.");

        // --- Admin removes a listing ---
        System.out.println("\n--- Admin Removing Listing LST-003 ---");
        admin.removeListing(l3, "Fraudulent seller info");

        // --- Delete a listing ---
        System.out.println("\n--- Deleting Listing LST-004 ---");
        marketplace.deleteListing("LST-004");

        // --- Display full listing details ---
        System.out.println("\n--- Full Details: LST-001 ---");
        Listing found = marketplace.findListingById("LST-001");
        if (found != null) found.displayListing();

        // --- Display Dashboards ---
        System.out.println("\n");
        seller1.showDashboard();
        System.out.println();
        buyer1.showDashboard();
        System.out.println();
        admin.showDashboard();

        // --- Display Favorites ---
        System.out.println("\n");
        buyer1.displayFavorites();
        buyer1.removeFavorite("LST-002");
        buyer1.displayFavorites();

        // --- Display messages ---
        System.out.println("\n");
        msg1.markAsRead();
        marketplace.displayAllMessages();

        // --- Verify Seller ---
        System.out.println("\n--- Admin Verifying Seller ---");
        admin.verifyUser(seller1);
        seller1.showDashboard();

        // --- Final Stats ---
        System.out.println("\n");
        marketplace.displayStats();

        System.out.println("\n--- Copy Constructor Demo ---");
        Buyer buyerCopy = new Buyer(buyer1);
        buyerCopy.setName("Sara Khan (Copy)");
        System.out.println("Original: " + buyer1.getProfileSummary());
        System.out.println("Copy:     " + buyerCopy.getProfileSummary());

        System.out.println("\n--- Polymorphism Demo ---");
        User[] users = { seller1, seller2, buyer1, buyer2, admin };
        for (User u : users) {
            System.out.println("  " + u.getName() + " -> Role: " + u.getRole());
        }

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║             Demonstration Complete           ║");
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}