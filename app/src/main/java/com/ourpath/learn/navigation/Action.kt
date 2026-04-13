package com.ourpath.learn.navigation

enum class Action {
    ADD,
    UPDATE,
    DELETE,
    DELETE_ALL,
    UNDO,
    NO_ACTION
}

fun String?.toAction(): Action {
    return when {
        this == "ADD" -> {
            Action.ADD
        }

        this == "UPDATE" -> {
            Action.UPDATE
        }

        this == "DELETE_ALL" -> {
            Action.DELETE_ALL
        }

        this == "DELETE" -> {
            Action.DELETE
        }

        this == "UNDO" -> {
            Action.UNDO
        }

        else -> {
            Action.NO_ACTION
        }
    }
}