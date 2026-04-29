package com.tapbi.spark.basejetpackcompose.data.model

import com.tapbi.spark.basejetpackcompose.common.models.LoadDataState


data class ResultListPageTemplate(var status: LoadDataState, var list: List<PagesTemplate>)