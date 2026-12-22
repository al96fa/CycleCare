package com.cyclecare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CycleCareHome() }
    }
}

@Composable
private fun CycleCareHome() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("CycleCare", style = MaterialTheme.typography.headlineLarge)
                Text("همراه هوشمند سلامت و چرخه شما")
                Card(shape = RoundedCornerShape(24.dp)) {
                    Column(Modifier.padding(18.dp)) {
                        Text("نمای روزانه", style = MaterialTheme.typography.titleLarge)
                        Text("روز چرخه پس از ثبت اطلاعات نمایش داده می‌شود.")
                    }
                }
                DailySection("۱. علائم معمول و محتمل", "پس از مشخص شدن مرحله چرخه و ثبت سوابق نمایش داده می‌شود.")
                DailySection("۲. پیشنهادهای امروز", "پیشنهادهای عمومی و غیرتشخیصی متناسب با وضعیت ثبت‌شده.")
                DailySection("۳. پیش‌بینی شخصی", "پس از جمع‌آوری داده کافی، الگوهای شخصی محاسبه می‌شوند.")
            }
        }
    }
}

@Composable
private fun DailySection(title: String, description: String) {
    Card(shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
