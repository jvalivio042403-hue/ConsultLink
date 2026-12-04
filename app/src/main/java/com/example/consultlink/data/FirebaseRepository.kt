package com.example.consultlink.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.example.consultlink.model.*

class FirebaseRepository {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()

    // --- Authentication ---
    fun login(email: String, password: String, onResult: (Boolean, String, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid
                onResult(true, "Login successful", uid)
            }
            .addOnFailureListener { e ->
                onResult(false, e.localizedMessage ?: "Authentication failed", null)
            }
    }

    fun register(email: String, password: String, onResult: (Boolean, String, String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid
                onResult(true, "Registration successful", uid)
            }
            .addOnFailureListener { e ->
                onResult(false, e.localizedMessage ?: "Registration failed", null)
            }
    }

    // --- Firestore Bookings (BR-01 Double Booking Transaction) ---
    // Example Firestore transaction for slot booking:
    // db.runTransaction { transaction -> ... }
}
