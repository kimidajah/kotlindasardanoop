package app

import data.Action

fun main() {
    // Anonymous Class untuk Action: Login
    val loginAction = object : Action {
        override fun execute() {
            println("User is logging in...")
        }
    }

    // Anonymous Class untuk Action: Logout
    val logoutAction = object : Action {
        override fun execute() {
            println("User is logging out...")
        }
    }

    // Anonymous Class untuk Action: Upload File
    val uploadAction = object : Action {
        override fun execute() {
            println("User is uploading a file...")
        }
    }

    // Eksekusi semua Action
    loginAction.execute()
    logoutAction.execute()
    uploadAction.execute()
}
