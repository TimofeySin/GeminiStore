package ru.timofeysin.geministore.models.orderModels

import ru.timofeysin.geministore.services.retrofit.order.RetrofitDataModelCodes
import ru.timofeysin.geministore.services.retrofit.order.RetrofitDataModelOrderGoods

class DataModelOrderGoods(orderGoods: RetrofitDataModelOrderGoods?) {
    var priceGoods: Float = 0.0F
    var totalGoods: Float = 0.0F
    var completeGoods: Float = 0.0F
    var nameGoods: String = ""
    var commentGoods: String = ""
    var address: String = ""
    var commentOrder: String = ""
    var id: String = ""
    var codes: MutableList<DataModelCodes> = mutableListOf()
    var deliveryTime: String = ""
    var clientName: String = ""
    var idBitrix: String = ""
    var idOrder: String = ""
    var unit: String = ""

    constructor() : this(RetrofitDataModelOrderGoods())

    init {
            this.id = orderGoods?.getId() ?: ""
            this.priceGoods = orderGoods?.getPriceGoods() ?: 0.0F
            this.totalGoods = orderGoods?.getTotalGoods() ?: 0.0F
            this.completeGoods = orderGoods?.getCompleteGoods() ?: 0.0F
            this.nameGoods = orderGoods?.getNameGoods() ?: ""
            this.commentGoods = orderGoods?.getCommentGoods() ?: ""
            this.address = orderGoods?.getAddress() ?: ""
            this.commentOrder = orderGoods?.getCommentOrder() ?: ""
            this.address = orderGoods?.getAddress() ?: ""
            this.clientName = orderGoods?.getClientName() ?: ""
            this.deliveryTime = orderGoods?.getClientName() ?: ""
            this.idBitrix = orderGoods?.getIdBitrix() ?: ""
            this.idOrder = orderGoods?.getIdOrder() ?: ""
            this.unit = orderGoods?.getUnit() ?: ""
        orderGoods?.getCodes()?.forEach {
            this.codes.add(DataModelCodes(it))
        }

    }


    fun getRetrofitDataModelOrderGoods(): RetrofitDataModelOrderGoods {
        val retrofitDataModelOrderGoods = RetrofitDataModelOrderGoods()
        retrofitDataModelOrderGoods.setCommentGoods(commentGoods)
        retrofitDataModelOrderGoods.setCompleteGoods(completeGoods)
        retrofitDataModelOrderGoods.setId(id)
        retrofitDataModelOrderGoods.setNameGoods(nameGoods)
        retrofitDataModelOrderGoods.setPriceGoods(priceGoods)
        retrofitDataModelOrderGoods.setTotalGoods(totalGoods)
        retrofitDataModelOrderGoods.setUnit(unit)

        val arrayCodes = arrayOfNulls<RetrofitDataModelCodes>(codes.size)
        for (i in arrayCodes.indices) {
            arrayCodes[i] = codes[i].getRetrofitDataModelCodes()
        }
        retrofitDataModelOrderGoods.setCodes(arrayCodes)

        return retrofitDataModelOrderGoods
    }
}

