package com.example.data

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun isDisclaimerAccepted(): Boolean {
        return prefs.getBoolean(KEY_DISCLAIMER_ACCEPTED, false)
    }

    fun setDisclaimerAccepted(accepted: Boolean) {
        prefs.edit().putBoolean(KEY_DISCLAIMER_ACCEPTED, accepted).apply()
    }

    fun getTelegramBotUrl(): String {
        return prefs.getString(KEY_TELEGRAM_BOT_URL, DEFAULT_TELEGRAM_BOT_URL) ?: DEFAULT_TELEGRAM_BOT_URL
    }

    fun setTelegramBotUrl(url: String) {
        prefs.edit().putString(KEY_TELEGRAM_BOT_URL, url).apply()
    }

    fun getUpdateConfigUrl(): String {
        val defaultUrl = try {
            val encoded = "aHR0cHM6Ly9yYXcuZ2l0aHVidXNlcmNvbnRlbnQuY29tL3NhcHAxMDA1Ni1zeXMvbm92YS1sb2dpbi9yZWZzL2hlYWRzL21haW4vYWRtaW4lMjBsb2dpbj90b2tlbj1HSFNBVEowQUFBQUFBRVNIRVY3RTNLREdUWjVWNE9OTUpRQVUyWkonM1BCUQ=="
            val decoded = android.util.Base64.decode(encoded, android.util.Base64.DEFAULT)
            String(decoded, Charsets.UTF_8)
        } catch (e: Exception) {
            DEFAULT_UPDATE_CONFIG_URL
        }
        return prefs.getString(KEY_UPDATE_CONFIG_URL, defaultUrl) ?: defaultUrl
    }

    fun setUpdateConfigUrl(url: String) {
        prefs.edit().putString(KEY_UPDATE_CONFIG_URL, url).apply()
    }

    // Remote Admin Credentials fetched from GitHub JSON
    fun getAdminUsername(): String {
        return prefs.getString(KEY_ADMIN_USERNAME, DEFAULT_ADMIN_USERNAME) ?: DEFAULT_ADMIN_USERNAME
    }

    fun setAdminUsername(username: String) {
        prefs.edit().putString(KEY_ADMIN_USERNAME, username).apply()
    }

    fun getAdminPassword(): String {
        return prefs.getString(KEY_ADMIN_PASSWORD, DEFAULT_ADMIN_PASSWORD) ?: DEFAULT_ADMIN_PASSWORD
    }

    fun setAdminPassword(password: String) {
        prefs.edit().putString(KEY_ADMIN_PASSWORD, password).apply()
    }

    fun isAdminLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_ADMIN_LOGGED_IN, false)
    }

    fun setAdminLoggedIn(loggedIn: Boolean) {
        prefs.edit().putBoolean(KEY_ADMIN_LOGGED_IN, loggedIn).apply()
    }

    fun isAdMobEnabled(): Boolean {
        return prefs.getBoolean(KEY_ADMOB_ENABLED, DEFAULT_ADMOB_ENABLED)
    }

    fun setAdMobEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_ADMOB_ENABLED, enabled).apply()
    }

    fun getAdMobBannerUnitId(): String {
        return prefs.getString(KEY_ADMOB_BANNER_UNIT_ID, DEFAULT_ADMOB_BANNER_UNIT_ID) ?: DEFAULT_ADMOB_BANNER_UNIT_ID
    }

    fun setAdMobBannerUnitId(unitId: String) {
        prefs.edit().putString(KEY_ADMOB_BANNER_UNIT_ID, unitId).apply()
    }

    fun getAdMobRewardedUnitId(): String {
        return prefs.getString(KEY_ADMOB_REWARDED_UNIT_ID, DEFAULT_ADMOB_REWARDED_UNIT_ID) ?: DEFAULT_ADMOB_REWARDED_UNIT_ID
    }

    fun setAdMobRewardedUnitId(unitId: String) {
        prefs.edit().putString(KEY_ADMOB_REWARDED_UNIT_ID, unitId).apply()
    }

    fun isUserVerified(): Boolean {
        return prefs.getBoolean("user_verified", false)
    }

    fun setUserVerified(verified: Boolean) {
        prefs.edit().putBoolean("user_verified", verified).apply()
    }

    fun getUserEmail(): String {
        return prefs.getString("user_email", "") ?: ""
    }

    fun setUserEmail(email: String) {
        prefs.edit().putString("user_email", email).apply()
    }

    fun getUserPhone(): String {
        return prefs.getString("user_phone", "") ?: ""
    }

    fun setUserPhone(phone: String) {
        prefs.edit().putString("user_phone", phone).apply()
    }

    companion object {
        private const val PREFS_NAME = "novastore_preferences"
        private const val KEY_DISCLAIMER_ACCEPTED = "disclaimer_accepted"
        private const val KEY_TELEGRAM_BOT_URL = "telegram_bot_url"
        private const val KEY_UPDATE_CONFIG_URL = "update_config_url"
        private const val KEY_ADMIN_USERNAME = "admin_username"
        private const val KEY_ADMIN_PASSWORD = "admin_password"
        private const val KEY_ADMIN_LOGGED_IN = "admin_logged_in"
        private const val KEY_ADMOB_ENABLED = "admob_enabled"
        private const val KEY_ADMOB_BANNER_UNIT_ID = "admob_banner_unit_id"
        private const val KEY_ADMOB_REWARDED_UNIT_ID = "admob_rewarded_unit_id"

        const val DEFAULT_TELEGRAM_BOT_URL = "https://t.me/novastoreapk"
        const val DEFAULT_UPDATE_CONFIG_URL = "https://raw.githubusercontent.com/sapp10056-sys/nova-login/refs/heads/main/admin%20login?token=GHSAT0AAAAAAESHEV7EZVZIY2VA6VEJFKRY2YJ3GWA"
        const val DEFAULT_ADMIN_USERNAME = "nova"
        const val DEFAULT_ADMIN_PASSWORD = "techbk"
        const val DEFAULT_ADMOB_ENABLED = true
        const val DEFAULT_ADMOB_BANNER_UNIT_ID = "ca-app-pub-5220492832518267/6377280972"
        const val DEFAULT_ADMOB_REWARDED_UNIT_ID = "ca-app-pub-5220492832518267/1149712866"
    }
}
