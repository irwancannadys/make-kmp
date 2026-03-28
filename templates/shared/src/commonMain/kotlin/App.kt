package {{PACKAGE_NAME}}

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import {{PACKAGE_NAME}}.navigation.SampleListRoute
import {{PACKAGE_NAME}}.navigation.SampleDetailRoute
import {{PACKAGE_NAME}}.presentation.SampleScreen
import {{PACKAGE_NAME}}.presentation.SampleDetailScreen
import {{PACKAGE_NAME}}.presentation.SampleViewModel
import org.koin.compose.koinInject

@Composable
fun App() {
    val navController = rememberNavController()
    val viewModel: SampleViewModel = koinInject()

    NavHost(
        navController = navController,
        startDestination = SampleListRoute
    ) {
        composable<SampleListRoute> {
            SampleScreen(
                onItemClick = { sampleId ->
                    navController.navigate(SampleDetailRoute(sampleId = sampleId))
                }
            )
        }
        composable<SampleDetailRoute> { backStackEntry ->
            val route: SampleDetailRoute = backStackEntry.toRoute()
            val sample = viewModel.getSampleById(route.sampleId)
            SampleDetailScreen(
                sample = sample,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
