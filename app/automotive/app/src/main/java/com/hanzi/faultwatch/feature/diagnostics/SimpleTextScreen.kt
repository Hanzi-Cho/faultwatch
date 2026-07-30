package com.hanzi.faultwatch.feature.diagnostics

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.ItemList
import androidx.car.app.model.ListTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template

class SimpleTextScreen(
    carContext: CarContext,
    private val title: String,
    private val lines: List<String>,
) : Screen(carContext) {
    override fun onGetTemplate(): Template {
        val listBuilder = ItemList.Builder()
        lines.forEach { line ->
            listBuilder.addItem(
                Row.Builder()
                    .setTitle(line)
                    .build(),
            )
        }

        return ListTemplate.Builder()
            .setSingleList(listBuilder.build())
            .setTitle(title)
            .setHeaderAction(Action.BACK)
            .build()
    }
}
