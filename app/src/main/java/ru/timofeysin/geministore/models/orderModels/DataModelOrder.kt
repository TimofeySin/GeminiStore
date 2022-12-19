package ru.timofeysin.geministore.models.orderModels

import ru.timofeysin.geministore.services.retrofit.order.RetrofitDataModelOrder
import ru.timofeysin.geministore.services.retrofit.order.RetrofitDataModelOrderGoods


class DataModelOrder(modelOrder: RetrofitDataModelOrder) {
    var commentOrder: String = ""
    var idOrder: String = ""
    var orderGoods: MutableList<DataModelOrderGoods> = mutableListOf()
    var clientName: String = ""
    var idBitrix: String = ""
    var deliveryTime: String = ""
    var status: String = ""
    var address: String = ""

    constructor() : this(RetrofitDataModelOrder())

    init {
        this.commentOrder = modelOrder.getCommentOrder()
        this.idOrder = modelOrder.getIdOrder()
        this.status = modelOrder.getStatus()
        this.address = modelOrder.getAddress()
        this.idBitrix = modelOrder.getIdBitrix()
        this.deliveryTime = modelOrder.getDeliveryTime()
        this.clientName = modelOrder.getClientName()
        modelOrder.getGoods().forEach {
            orderGoods.add(DataModelOrderGoods(it))
        }
    }

    fun getRetrofitDataModelOrder(): RetrofitDataModelOrder {
        val retrofitDataModelOrder = RetrofitDataModelOrder()
        retrofitDataModelOrder.setIdOrder(idOrder)
        retrofitDataModelOrder.setCommentOrder(commentOrder)
        retrofitDataModelOrder.setClientName(clientName)
        retrofitDataModelOrder.setIdBitrix(idBitrix)

        val arrayGoods = arrayOfNulls<RetrofitDataModelOrderGoods>(orderGoods.size)
        for (i in arrayGoods.indices) {
            arrayGoods[i] = orderGoods[i].getRetrofitDataModelOrderGoods()
        }
        retrofitDataModelOrder.setGoods(arrayGoods)
        return retrofitDataModelOrder
    }

}