package com.spring_boot.tutorial.utils

import java.util.UUID

object AppUtils {
    fun isUUIDValid(uuid: String): Boolean {
        return  runCatching {
            UUID.fromString(uuid)
        }.isSuccess
    }
}