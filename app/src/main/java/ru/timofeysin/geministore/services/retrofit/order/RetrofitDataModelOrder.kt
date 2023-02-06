package ru.timofeysin.geministore.services.retrofit.order

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class RetrofitDataModelOrder {

    @SerializedName("comment_order")
    @Expose
    private var commentOrder: String = ""

    fun getCommentOrder(): String {
        return commentOrder
    }

    fun setCommentOrder(value :String) {
        commentOrder = value
    }

    @SerializedName("idOrder")
    @Expose
    private var idOrder: String = ""

    fun getIdOrder(): String {
        return idOrder
    }

    fun setIdOrder(value :String) {
        idOrder = value
    }

    @SerializedName("goods")
    @Expose
    private var goods: Array<RetrofitDataModelOrderGoods?> = arrayOf(RetrofitDataModelOrderGoods())

    fun getGoods():  Array<RetrofitDataModelOrderGoods?> {
        return goods
    }

    fun setGoods(value : Array<RetrofitDataModelOrderGoods?>)   {
        goods = value
    }

    @SerializedName("clientName")
    @Expose
    private var clientName: String = ""

    fun getClientName(): String {
        return clientName
    }

    fun setClientName(value :String) {
        clientName = value
    }

    @SerializedName("idBitrix")
    @Expose
    private var idBitrix: String = ""

    fun getIdBitrix(): String {
        return idBitrix
    }

    fun setIdBitrix(value :String) {
        idBitrix = value
    }

    @SerializedName("delivery_time")
    @Expose
    private var deliveryTime: String = ""

    fun getDeliveryTime(): String {
        return deliveryTime
    }

    @SerializedName("status")
    @Expose
    private var status: String = ""

    fun getStatus(): String {
        return status
    }

    @SerializedName("address")
    @Expose
    private var address: String = ""

    fun getAddress(): String {
        return address
    }
    fun setAddress(value :  String) {
        address = value
    }

    @SerializedName("type_pay")
    @Expose
    private var typePay: String = ""

    fun getTypePay(): String {
        return typePay
    }
    fun setTypePay(value :  String) {
        typePay = value
    }

    @SerializedName("type_delivery")
    @Expose
    private var typeDelivery: String = ""

    fun getTypeDelivery(): String {
        return typeDelivery
    }
    fun setTypeDelivery(value :  String) {
        typeDelivery = value
    }

    @SerializedName("comment_client")
    @Expose
    private var commentClient: String = ""

    fun getCommentClient(): String {
        return commentClient
    }
    fun setCommentClient(value :  String) {
        commentClient = value
    }

    @SerializedName("phone")
    @Expose
    private var phone: String = ""

    fun getPhone(): String {
        return phone
    }
    fun setPhone(value :  String) {
        phone = value
    }

    @SerializedName("email")
    @Expose
    private var email: String = ""

    fun getEmail(): String {
        return email
    }
    fun setEmail(value :  String) {
        email = value
    }



}