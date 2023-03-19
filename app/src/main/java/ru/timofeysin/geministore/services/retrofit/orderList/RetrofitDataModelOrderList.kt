package ru.timofeysin.geministore.services.retrofit.orderList

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class RetrofitDataModelOrderList {

    @SerializedName("idOrder")
    @Expose
    private val idOrder: String = ""

    fun getIdOrder(): String {
        return idOrder
    }

    @SerializedName("date_order")
    @Expose
    private val dateOrder: String = ""

    fun getDateOrder(): String {
        return dateOrder
    }

    @SerializedName("Comment")
    @Expose
    private val comment: String = ""

    fun getComment(): String {
        return comment
    }

    @SerializedName("ClientName")
    @Expose
    private val clientName: String = ""

    fun getClientName(): String {
        return clientName
    }

    @SerializedName("delivery_time")
    @Expose
    private val deliveryTime: String = ""

    fun getDeliveryTime(): String {
        return deliveryTime
    }

    @SerializedName("mobile")
    @Expose
    private val mobile: String = ""

    fun getMobile(): String {
        return mobile
    }

    @SerializedName("QuantityFull")
    @Expose
    private val quantityFull: Float = 0.0F

    fun getQuantityFull(): Float {
        return quantityFull
    }

    @SerializedName("NumPositions")
    @Expose
    private val numPositions: Int = 0

    fun getIdNumPositions(): Int {
        return numPositions
    }

    @SerializedName("QuantityComplete")
    @Expose
    private val quantityComplete: Float = 0.0F

    fun getQuantityComplete(): Float {
        return quantityComplete
    }

    @SerializedName("orderSum")
    @Expose
    private val orderSum: Float = 0.0F

    fun getOrderSum(): Float {
        return orderSum
    }

    @SerializedName("idBitrix")
    @Expose
    private val idBitrix: String = ""

    fun getIdBitrix(): String {
        return idBitrix
    }



}