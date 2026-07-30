package com.hanzi.faultwatch.feature.root

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.ItemList
import androidx.car.app.model.ListTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template
import com.hanzi.faultwatch.R
import com.hanzi.faultwatch.data.ai.FakeAiSummaryRepository
import com.hanzi.faultwatch.feature.diagnostics.SimpleTextScreen

class FaultWatchHomeScreen(
    carContext: CarContext,
    private val aiSummaryRepository: FakeAiSummaryRepository,
) : Screen(carContext) {
    override fun onGetTemplate(): Template {
        val items = ItemList.Builder()
            .addItem(
                Row.Builder()
                    .setTitle(carContext.getString(R.string.home_vehicle))
                    .addText("VHAL, CarService, CarPropertyManager flow")
                    .setOnClickListener {
                        screenManager.push(
                            SimpleTextScreen(
                                carContext = carContext,
                                title = carContext.getString(R.string.home_vehicle),
                                lines = listOf(
                                    "Signal source: standard and vendor vehicle properties",
                                    "Goal: fake, bench, and real providers behind one seam",
                                    "Next: VehicleSignalProvider and snapshots",
                                ),
                            ),
                        )
                    }
                    .build(),
            )
            .addItem(
                Row.Builder()
                    .setTitle(carContext.getString(R.string.home_architecture))
                    .addText("Deterministic diagnostics first, AI second")
                    .setOnClickListener {
                        screenManager.push(
                            SimpleTextScreen(
                                carContext = carContext,
                                title = carContext.getString(R.string.home_architecture),
                                lines = listOf(
                                    "Sensors and ECU feed Vehicle HAL",
                                    "CarService and CarPropertyManager stay inside Android",
                                    "AI never makes the first safety-critical diagnosis",
                                ),
                            ),
                        )
                    }
                    .build(),
            )
            .addItem(
                Row.Builder()
                    .setTitle(carContext.getString(R.string.home_contracts))
                    .addText("Shared contracts for findings and AI summaries")
                    .setOnClickListener {
                        screenManager.push(
                            SimpleTextScreen(
                                carContext = carContext,
                                title = carContext.getString(R.string.home_contracts),
                                lines = listOf(
                                    "VehicleSignalSnapshot",
                                    "DiagnosticFinding",
                                    "AiSummaryRequest / AiSummaryResponse",
                                ),
                            ),
                        )
                    }
                    .build(),
            )
            .addItem(
                Row.Builder()
                    .setTitle(carContext.getString(R.string.home_ai_summary))
                    .addText(aiSummaryRepository.getSummaryLine())
                    .setOnClickListener {
                        screenManager.push(
                            SimpleTextScreen(
                                carContext = carContext,
                                title = carContext.getString(R.string.home_ai_summary),
                                lines = listOf(
                                    aiSummaryRepository.getSummaryLine(),
                                    "Current stage: fake summary provider",
                                    "Next stage: local model adapter and offline runtime",
                                ),
                            ),
                        )
                    }
                    .build(),
            )
            .addItem(
                Row.Builder()
                    .setTitle(carContext.getString(R.string.home_roadmap))
                    .addText("Architecture -> Build -> Design -> AI -> On-device")
                    .setOnClickListener {
                        screenManager.push(
                            SimpleTextScreen(
                                carContext = carContext,
                                title = carContext.getString(R.string.home_roadmap),
                                lines = listOf(
                                    "Step 1: architecture foundation",
                                    "Step 2: app shell, API, build",
                                    "Step 3: design-system and copy",
                                    "Step 4: basic AI summary",
                                    "Step 5: on-device AI evolution",
                                ),
                            ),
                        )
                    }
                    .build(),
            )

        return ListTemplate.Builder()
            .setSingleList(items.build())
            .setTitle(carContext.getString(R.string.app_name))
            .setHeaderAction(Action.APP_ICON)
            .build()
    }
}
