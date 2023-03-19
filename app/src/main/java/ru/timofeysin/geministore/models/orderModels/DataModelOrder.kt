package ru.timofeysin.geministore.models.orderModels

import ru.timofeysin.geministore.services.retrofit.order.RetrofitDataModelOrder
import ru.timofeysin.geministore.services.retrofit.order.RetrofitDataModelOrderGoods


class DataModelOrder(modelOrder: RetrofitDataModelOrder, type: Int) {
    var idOrder: String = ""
    var commentClient: String = ""
    var commentOrder: String = ""
    var deliveryTime: String = ""
    var address: String = ""
    var typeDelivery: String = ""
    var typePay: String = ""
    var status: String = ""
    var idBitrix: String = ""
    var clientName: String = ""
    var email: String = ""
    var phone: String = ""
    var orderGoods: MutableList<DataModelOrderGoods> = mutableListOf()

    constructor() : this(RetrofitDataModelOrder(),1)

    init {
        this.commentOrder = modelOrder.getCommentOrder()
        this.idOrder = modelOrder.getIdOrder()
        this.commentClient = modelOrder.getCommentClient()
        this.typeDelivery = modelOrder.getTypeDelivery()
        this.typePay = modelOrder.getTypePay()
        this.email = modelOrder.getEmail()
        this.phone = modelOrder.getPhone()
        this.status = modelOrder.getStatus()
        this.address = modelOrder.getAddress()
        this.idBitrix = modelOrder.getIdBitrix()
        this.deliveryTime = modelOrder.getDeliveryTime()
        this.clientName = modelOrder.getClientName()
        if (type == 2){orderGoods.add(DataModelOrderGoods(null))}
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
        retrofitDataModelOrder.setAddress(address)
        retrofitDataModelOrder.setCommentClient(commentClient)
        retrofitDataModelOrder.setTypeDelivery(typeDelivery)
        retrofitDataModelOrder.setTypePay(typePay)
        retrofitDataModelOrder.setEmail(email)
        retrofitDataModelOrder.setPhone(phone)
        val arrayGoods = arrayOfNulls<RetrofitDataModelOrderGoods>(orderGoods.size)
        for (i in arrayGoods.indices) {
            arrayGoods[i] = orderGoods[i].getRetrofitDataModelOrderGoods()
        }
        retrofitDataModelOrder.setGoods(arrayGoods)
        return retrofitDataModelOrder
    }

}