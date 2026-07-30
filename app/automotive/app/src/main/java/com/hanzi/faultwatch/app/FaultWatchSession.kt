package com.hanzi.faultwatch.app

import android.content.Intent
import androidx.car.app.Screen
import androidx.car.app.Session
import com.hanzi.faultwatch.data.ai.FakeAiSummaryRepository
import com.hanzi.faultwatch.feature.root.FaultWatchHomeScreen

class FaultWatchSession(
    private val aiSummaryRepository: FakeAiSummaryRepository,
) : Session() {
    override fun onCreateScreen(intent: Intent): Screen {
        return FaultWatchHomeScreen(carContext, aiSummaryRepository)
    }
}
