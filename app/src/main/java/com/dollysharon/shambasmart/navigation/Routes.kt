package com.dollysharon.shambasmart.navigation
// Core screens
const val ROUT_HOME = "home"
const val ROUT_SPLASH = "splash"
const val ROUT_SETUP = "setup"

// Feature screens
const val ROUT_TIPS = "tips"
const val ROUT_PRICES = "prices"
const val ROUT_CREATE_LISTING = "create_listing"
const val ROUT_MARKETPLACE = "marketplace"

// Authentication
const val ROUT_REGISTER = "register"
const val ROUT_LOGIN = "login"

// (Optional) CRUD for Listings
const val ROUT_ADD_LISTING = "add_listing"
const val ROUT_LISTING_LIST = "listing_list"
const val ROUT_EDIT_LISTING = "edit_listing/{listingId}"

// Weather
const val ROUT_WEATHER = "weather"
const val ROUT_SETTINGS = "settings"
// ------------------------------
// New screens we added
// ------------------------------

// Buyer flow
const val ROUT_LISTING_DETAILS = "listing_details/{listingId}"
fun listingDetailsRoute(listingId: Int) = "listing_details/$listingId"

const val ROUT_SEARCH = "search"
const val ROUT_FILTERS = "filters"
const val ROUT_RESULTS = "results?query={query}"

// Seller flow
const val ROUT_MY_LISTINGS = "my_listings"

// Messaging
const val ROUT_INBOX = "inbox"

const val ROUT_PROFILE = "profile"
const val ROUT_NOTIFICATIONS = "notifications"  // Buyer flow

const val ROUT_ORDERS = "orders"  // Buyer flow

const val ROUT_SAVED = "saved"

const val ROUT_orderrequest = "orderrequest" // Buyer flow

const val ROUT_CHAT = "chat/{threadId}"
fun chatRoute(threadId: String) = "chat/$threadId"
const val ROUT_DEBUG= "debug"
