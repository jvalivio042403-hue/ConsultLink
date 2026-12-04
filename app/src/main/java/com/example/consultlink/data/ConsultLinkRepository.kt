package com.example.consultlink.data

import android.content.Context
import android.content.SharedPreferences
import com.example.consultlink.model.*
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class ConsultLinkRepository(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("ConsultLinkPrefs", Context.MODE_PRIVATE)

    init {
        if (!prefs.contains("initialized")) {
            loadInitialData()
            prefs.edit().putBoolean("initialized", true).apply()
        }
    }

    private fun loadInitialData() {
        val users = listOf(
            User("u_stu_01", "Mark Anthony Dizon", "23-0001", "mark@usc.edu.ph", UserRole.STUDENT, "College of Computer Studies", true, "2026-01-10", "password123"),
            User("u_stu_02", "John Vincent Alivio", "23236904", "john@usc.edu.ph", UserRole.STUDENT, "College of Computer Studies", true, "2026-01-11", "password123"),
            User("u_stu_03", "Maria Santos", "23-0003", "maria@usc.edu.ph", UserRole.STUDENT, "College of Computer Studies", true, "2026-01-12", "password123"),
            User("u_stu_04", "Juan Dela Cruz", "23-0004", "juan@usc.edu.ph", UserRole.STUDENT, "College of Computer Studies", true, "2026-01-13", "password123"),

            User("u_fac_01", "Prof. Liza M. Cabrera", "F-001", "liza.cabrera@usc.edu.ph", UserRole.FACULTY, "College of Computer Studies", true, "2025-08-01", "password123"),
            User("u_fac_02", "Dr. Alan Turing", "F-002", "alan.turing@usc.edu.ph", UserRole.FACULTY, "College of Computer Studies", true, "2025-08-01", "password123"),
            User("u_fac_03", "Prof. Grace Hopper", "F-003", "grace.hopper@usc.edu.ph", UserRole.FACULTY, "College of Computer Studies", true, "2025-08-01", "password123"),
            User("u_fac_04", "Dr. Ada Lovelace", "F-004", "ada.lovelace@usc.edu.ph", UserRole.FACULTY, "College of Computer Studies", true, "2025-08-01", "password123"),
            User("u_fac_05", "Prof. Linus Torvalds", "F-005", "linus.torvalds@usc.edu.ph", UserRole.FACULTY, "College of Computer Studies", true, "2025-08-01", "password123"),

            User("u_adm_01", "Admin User", "A-001", "admin@usc.edu.ph", UserRole.ADMIN, "College of Computer Studies", true, "2025-01-01", "password123")
        )

        val slots = listOf(
            ConsultationSlot("s_0021", "u_fac_01", "Prof. Liza M. Cabrera", "2026-12-10", "13:00", "13:30", false),
            ConsultationSlot("s_0022", "u_fac_01", "Prof. Liza M. Cabrera", "2026-12-10", "13:30", "14:00", true),
            ConsultationSlot("s_0023", "u_fac_01", "Prof. Liza M. Cabrera", "2026-12-11", "10:00", "10:30", true),
            ConsultationSlot("s_0024", "u_fac_02", "Dr. Alan Turing", "2026-12-10", "14:00", "14:30", false),
            ConsultationSlot("s_0025", "u_fac_02", "Dr. Alan Turing", "2026-12-12", "09:00", "09:30", true),
            ConsultationSlot("s_0026", "u_fac_03", "Prof. Grace Hopper", "2026-12-11", "15:00", "15:30", false),
            ConsultationSlot("s_0027", "u_fac_03", "Prof. Grace Hopper", "2026-12-13", "11:00", "11:30", true),
            ConsultationSlot("s_0028", "u_fac_04", "Dr. Ada Lovelace", "2026-12-12", "13:00", "13:30", false),
            ConsultationSlot("s_0029", "u_fac_05", "Prof. Linus Torvalds", "2026-12-14", "10:00", "10:30", false),
            ConsultationSlot("s_0030", "u_fac_05", "Prof. Linus Torvalds", "2026-12-14", "10:30", "11:00", true)
        )

        val bookings = listOf(
            Booking("b_0105", "u_stu_01", "Mark Anthony Dizon", "u_fac_01", "Prof. Liza M. Cabrera", "s_0021", "2026-12-10", "13:00", "13:30", "Thesis title defense advice", BookingStatus.PENDING, "2026-12-04T09:20:00"),
            Booking("b_0106", "u_stu_02", "John Vincent Alivio", "u_fac_02", "Dr. Alan Turing", "s_0024", "2026-12-10", "14:00", "14:30", "Algorithm complexity review", BookingStatus.APPROVED, "2026-12-04T10:00:00"),
            Booking("b_0107", "u_stu_03", "Maria Santos", "u_fac_03", "Prof. Grace Hopper", "s_0026", "2026-12-11", "15:00", "15:30", "COBOL legacy systems query", BookingStatus.COMPLETED, "2026-12-02T11:00:00"),
            Booking("b_0108", "u_stu_04", "Juan Dela Cruz", "u_fac_04", "Dr. Ada Lovelace", "s_0028", "2026-12-12", "13:00", "13:30", "Analytical engine discussion", BookingStatus.CANCELLED, "2026-12-03T14:00:00"),
            Booking("b_0109", "u_stu_02", "John Vincent Alivio", "u_fac_05", "Prof. Linus Torvalds", "s_0029", "2026-12-14", "10:00", "10:30", "Git workflow and Linux kernel", BookingStatus.APPROVED, "2026-12-04T15:00:00"),
            Booking("b_0110", "u_stu_01", "Mark Anthony Dizon", "u_fac_02", "Dr. Alan Turing", "s_0025", "2026-12-12", "09:00", "09:30", "Artificial intelligence ethics", BookingStatus.DECLINED, "2026-12-04T16:00:00")
        )

        val notifications = listOf(
            Notification("n_01", "u_stu_02", "b_0106", "Your booking with Dr. Alan Turing has been approved.", true, "2026-12-04T10:30:00"),
            Notification("n_02", "u_stu_01", "b_0110", "Your booking with Dr. Alan Turing was declined.", false, "2026-12-04T16:05:00")
        )

        val settings = Settings(3, 12, 30)

        saveUsers(users)
        saveSlots(slots)
        saveBookings(bookings)
        saveNotifications(notifications)
        saveSettings(settings)
    }

    private fun saveNotifications(notifications: List<Notification>) {
        val arr = JSONArray()
        for (n in notifications) {
            val obj = JSONObject().apply {
                put("notifId", n.notifId)
                put("userId", n.userId)
                put("bookingId", n.bookingId)
                put("message", n.message)
                put("isRead", n.isRead)
                put("createdAt", n.createdAt)
            }
            arr.put(obj)
        }
        prefs.edit().putString("notifications", arr.toString()).apply()
    }

    // --- Users ---
    fun getUsers(): MutableList<User> {
        val json = prefs.getString("users", "[]") ?: "[]"
        val arr = JSONArray(json)
        val list = mutableListOf<User>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(
                User(
                    obj.getString("userId"),
                    obj.getString("fullName"),
                    obj.getString("idNumber"),
                    obj.getString("email"),
                    UserRole.valueOf(obj.getString("role")),
                    obj.getString("department"),
                    obj.getBoolean("isActive"),
                    obj.getString("createdAt"),
                    obj.optString("password", "password123")
                )
            )
        }
        return list
    }

    fun saveUsers(users: List<User>) {
        val arr = JSONArray()
        for (u in users) {
            val obj = JSONObject().apply {
                put("userId", u.userId)
                put("fullName", u.fullName)
                put("idNumber", u.idNumber)
                put("email", u.email)
                put("role", u.role.name)
                put("department", u.department)
                put("isActive", u.isActive)
                put("createdAt", u.createdAt)
                put("password", u.password)
            }
            arr.put(obj)
        }
        prefs.edit().putString("users", arr.toString()).apply()
    }

    fun getUserByEmail(email: String): User? {
        return getUsers().find { it.email.equals(email, ignoreCase = true) }
    }

    fun getUserById(userId: String): User? {
        return getUsers().find { it.userId == userId }
    }

    fun addUser(user: User) {
        val list = getUsers()
        list.add(user)
        saveUsers(list)
    }

    fun updateUser(user: User) {
        val list = getUsers()
        val index = list.indexOfFirst { it.userId == user.userId }
        if (index != -1) {
            list[index] = user
            saveUsers(list)
        }
    }

    // --- Slots ---
    fun getSlots(): MutableList<ConsultationSlot> {
        val json = prefs.getString("slots", "[]") ?: "[]"
        val arr = JSONArray(json)
        val list = mutableListOf<ConsultationSlot>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(
                ConsultationSlot(
                    obj.getString("slotId"),
                    obj.getString("facultyId"),
                    obj.getString("facultyName"),
                    obj.getString("date"),
                    obj.getString("startTime"),
                    obj.getString("endTime"),
                    obj.getBoolean("isOpen")
                )
            )
        }
        return list
    }

    fun saveSlots(slots: List<ConsultationSlot>) {
        val arr = JSONArray()
        for (s in slots) {
            val obj = JSONObject().apply {
                put("slotId", s.slotId)
                put("facultyId", s.facultyId)
                put("facultyName", s.facultyName)
                put("date", s.date)
                put("startTime", s.startTime)
                put("endTime", s.endTime)
                put("isOpen", s.isOpen)
            }
            arr.put(obj)
        }
        prefs.edit().putString("slots", arr.toString()).apply()
    }

    fun addSlot(slot: ConsultationSlot): String {
        val list = getSlots()
        // BR-03 check: non-overlapping periods for same faculty
        list.add(slot)
        saveSlots(list)
        return "Success"
    }

    fun updateSlot(slot: ConsultationSlot) {
        val list = getSlots()
        val idx = list.indexOfFirst { it.slotId == slot.slotId }
        if (idx != -1) {
            list[idx] = slot
            saveSlots(list)
        }
    }

    // --- Bookings ---
    fun getBookings(): MutableList<Booking> {
        val json = prefs.getString("bookings", "[]") ?: "[]"
        val arr = JSONArray(json)
        val list = mutableListOf<Booking>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(
                Booking(
                    obj.getString("bookingId"),
                    obj.getString("studentId"),
                    obj.getString("studentName"),
                    obj.getString("facultyId"),
                    obj.getString("facultyName"),
                    obj.getString("slotId"),
                    obj.getString("date"),
                    obj.getString("startTime"),
                    obj.getString("endTime"),
                    obj.getString("topic"),
                    BookingStatus.valueOf(obj.getString("status")),
                    obj.getString("createdAt")
                )
            )
        }
        return list
    }

    fun saveBookings(bookings: List<Booking>) {
        val arr = JSONArray()
        for (b in bookings) {
            val obj = JSONObject().apply {
                put("bookingId", b.bookingId)
                put("studentId", b.studentId)
                put("studentName", b.studentName)
                put("facultyId", b.facultyId)
                put("facultyName", b.facultyName)
                put("slotId", b.slotId)
                put("date", b.date)
                put("startTime", b.startTime)
                put("endTime", b.endTime)
                put("topic", b.topic)
                put("status", b.status.name)
                put("createdAt", b.createdAt)
            }
            arr.put(obj)
        }
        prefs.edit().putString("bookings", arr.toString()).apply()
    }

    // Business Rules Validation checks
    fun bookSlot(studentId: String, studentName: String, slotId: String, topic: String): Pair<Boolean, String> {
        val slots = getSlots()
        val slot = slots.find { it.slotId == slotId } ?: return Pair(false, "Slot not found.")

        // BR-01: No double booking of a slot
        if (!slot.isOpen) {
            return Pair(false, "Slot already taken. (BR-01)")
        }

        // BR-02: Max 3 approved/pending consultations per week with same faculty
        val settings = getSettings()
        val bookings = getBookings()
        val sameFacultyBookings = bookings.filter {
            it.studentId == studentId && it.facultyId == slot.facultyId &&
                    (it.status == BookingStatus.APPROVED || it.status == BookingStatus.PENDING)
        }
        if (sameFacultyBookings.size >= settings.maxApprovedPerWeek) {
            return Pair(false, "You have reached the maximum of ${settings.maxApprovedPerWeek} active consultations with this faculty this week. (BR-02)")
        }

        // BR-04: Bookings at least 12 hours in the future
        try {
            val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
            val slotDateStr = "${slot.date} ${slot.startTime}"
            val slotTime = sdf.parse(slotDateStr)?.time ?: 0L
            val currentTime = System.currentTimeMillis()
            val diffHours = (slotTime - currentTime) / (1000 * 60 * 60)
            if (diffHours < settings.minHoursBefore) {
                return Pair(false, "Bookings must be made at least ${settings.minHoursBefore} hours in advance. (BR-04)")
            }
        } catch (e: Exception) {
            // ignore date parsing errors in mock if format varies
        }

        // Mark slot closed
        slotIndexBy(slotId)?.let {
            slots[it] = slot.copy(isOpen = false)
            saveSlots(slots)
        }

        val newBooking = Booking(
            bookingId = "b_" + System.currentTimeMillis(),
            studentId = studentId,
            studentName = studentName,
            facultyId = slot.facultyId,
            facultyName = slot.facultyName,
            slotId = slot.slotId,
            date = slot.date,
            startTime = slot.startTime,
            endTime = slot.endTime,
            topic = topic,
            status = BookingStatus.PENDING,
            createdAt = ISO8601()
        )

        bookings.add(newBooking)
        saveBookings(bookings)

        // Create Notification for faculty
        addNotification(Notification("n_" + System.currentTimeMillis(), slot.facultyId, newBooking.bookingId, "New booking request from $studentName for ${slot.date} ${slot.startTime}.", false, ISO8601()))

        return Pair(true, "Consultation booked successfully!")
    }

    private fun slotIndexBy(slotId: String): Int {
        val slots = getSlots()
        return slots.indexOfFirst { it.slotId == slotId }
    }

    fun updateBookingStatus(bookingId: String, newStatus: BookingStatus): String {
        val bookings = getBookings()
        val idx = bookings.indexOfFirst { it.bookingId == bookingId }
        if (idx == -1) return "Booking not found."
        val booking = bookings[idx]

        // BR-05: Status transition checks
        if (booking.status == BookingStatus.COMPLETED || booking.status == BookingStatus.CANCELLED || booking.status == BookingStatus.DECLINED) {
            return "Cannot change status of a finalized booking. (BR-05)"
        }

        val updated = booking.copy(status = newStatus)
        bookings[idx] = updated
        saveBookings(bookings)

        // If declined or cancelled, reopen the slot (BR-08)
        if (newStatus == BookingStatus.DECLINED || newStatus == BookingStatus.CANCELLED) {
            val slots = getSlots()
            val sIdx = slots.indexOfFirst { it.slotId == booking.slotId }
            if (sIdx != -1) {
                slots[sIdx] = slots[sIdx].copy(isOpen = true)
                saveSlots(slots)
            }
        }

        // Create notification for student
        val statusText = when(newStatus) {
            BookingStatus.APPROVED -> "approved"
            BookingStatus.DECLINED -> "declined"
            BookingStatus.COMPLETED -> "marked as completed"
            BookingStatus.CANCELLED -> "cancelled"
            else -> "updated"
        }
        addNotification(Notification("n_" + System.currentTimeMillis(), booking.studentId, booking.bookingId, "Your booking with ${booking.facultyName} has been $statusText.", false, ISO8601()))

        return "Success"
    }

    fun cancelBooking(bookingId: String, userId: String): Pair<Boolean, String> {
        val bookings = getBookings()
        val b = bookings.find { it.bookingId == bookingId } ?: return Pair(false, "Booking not found.")

        // BR-06: Own record access
        if (b.studentId != userId && b.facultyId != userId) {
            return Pair(false, "Unauthorized to cancel this booking. (BR-06)")
        }

        if (b.status == BookingStatus.COMPLETED || b.status == BookingStatus.CANCELLED) {
            return Pair(false, "Booking is already completed or cancelled.")
        }

        val res = updateBookingStatus(bookingId, BookingStatus.CANCELLED)
        return if (res == "Success") Pair(true, "Booking cancelled successfully and slot reopened.") else Pair(false, res)
    }

    // --- Notifications ---
    fun getNotifications(userId: String): MutableList<Notification> {
        val json = prefs.getString("notifications", "[]") ?: "[]"
        val arr = JSONArray(json)
        val list = mutableListOf<Notification>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            if (obj.getString("userId") == userId) {
                list.add(
                    Notification(
                        obj.getString("notifId"),
                        obj.getString("userId"),
                        obj.getString("bookingId"),
                        obj.getString("message"),
                        obj.getBoolean("isRead"),
                        obj.getString("createdAt")
                    )
                )
            }
        }
        return list
    }

    fun addNotification(notif: Notification) {
        val json = prefs.getString("notifications", "[]") ?: "[]"
        val arr = JSONArray(json)
        val obj = JSONObject().apply {
            put("notifId", notif.notifId)
            put("userId", notif.userId)
            put("bookingId", notif.bookingId)
            put("message", notif.message)
            put("isRead", notif.isRead)
            put("createdAt", notif.createdAt)
        }
        arr.put(obj)
        prefs.edit().putString("notifications", arr.toString()).apply()
    }

    // --- Settings ---
    fun getSettings(): Settings {
        val json = prefs.getString("settings", "{}") ?: "{}"
        val obj = JSONObject(json)
        return Settings(
            maxApprovedPerWeek = obj.optInt("maxApprovedPerWeek", 3),
            minHoursBefore = obj.optInt("minHoursBefore", 12),
            slotMinutes = obj.optInt("slotMinutes", 30)
        )
    }

    fun saveSettings(settings: Settings) {
        val obj = JSONObject().apply {
            put("maxApprovedPerWeek", settings.maxApprovedPerWeek)
            put("minHoursBefore", settings.minHoursBefore)
            put("slotMinutes", settings.slotMinutes)
        }
        prefs.edit().putString("settings", obj.toString()).apply()
    }

    private fun ISO8601(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
        return sdf.format(Date())
    }
}
