package {{PACKAGE_NAME}}.navigation

import kotlinx.serialization.Serializable

@Serializable
object SampleListRoute

@Serializable
data class SampleDetailRoute(val sampleId: Int)
