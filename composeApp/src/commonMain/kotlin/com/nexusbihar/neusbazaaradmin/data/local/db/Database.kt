package com.nexusbihar.neusbazaaradmin.data.local.db

class Database(
    driverFactory: DatabaseDriverFactory
) {
    private val database = AppDatabase(driverFactory.createDriver())

    val userQueries = database.userQueries
}
