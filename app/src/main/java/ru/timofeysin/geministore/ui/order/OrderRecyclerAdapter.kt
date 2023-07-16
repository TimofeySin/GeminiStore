package ru.timofeysin.geministore.ui.order

import android.annotation.SuppressLint
import android.content.Context
import android.opengl.Visibility
import android.text.Editable
import android.text.Spannable
import android.text.SpannableStringBuilder
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.View.GONE
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.text.color
import androidx.core.text.set
import androidx.recyclerview.widget.RecyclerView
import ru.timofeysin.geministore.R
import ru.timofeysin.geministore.models.orderModels.DataModelOrderGoods
import ru.timofeysin.geministore.services.glide.ServiceGlide


class OrderRecyclerAdapter(
    private val arrayModelOrderGood: MutableList<DataModelOrderGoods>,
    fragmentModel: OrderViewModel,
    private val orderViewModel: OrderViewModel
) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private val fragmentModelNew = fragmentModel

    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val priceGoods: TextView = itemView.findViewById(R.id.good_price)
        val totalGoods: TextView = itemView.findViewById(R.id.good_total)
        val nameGoods: TextView = itemView.findViewById(R.id.good_description)
        val commentGoods: TextView = itemView.findViewById(R.id.good_comment)
        val imageGoods: ImageView = itemView.findViewById(R.id.good_image)
        val buttonClear: Button = itemView.findViewById(R.id.button_clear)
        val enterQuantity: Button = itemView.findViewById(R.id.enter_quantity)
        val minusQuantity: Button = itemView.findViewById(R.id.minus)
        val plusQuantity: Button = itemView.findViewById(R.id.plus)
        val enter: Button = itemView.findViewById(R.id.enter)
        val quant: CardView = itemView.findViewById(R.id.quant)
        val quantaty: EditText = itemView.findViewById(R.id.quantaty)
        val rollup: LinearLayout = itemView.findViewById(R.id.rollup)
        val mainFrame :FrameLayout = itemView.findViewById(R.id.main_frame)
    }

    class MyViewHolderFirst(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val address: TextView = itemView.findViewById(R.id.address)
        val email: TextView = itemView.findViewById(R.id.email)
        val phone: TextView = itemView.findViewById(R.id.phone)
        val typePay: TextView = itemView.findViewById(R.id.type_pay)
        val status: TextView = itemView.findViewById(R.id.status_text)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val itemView: View = LayoutInflater.from(parent.context)
            .inflate(viewType, parent, false)
        return if (viewType == R.layout.first_order_goods_item) {
            MyViewHolderFirst(itemView)
        } else {
            MyViewHolder(itemView)
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is MyViewHolderFirst -> getViewHolderZeroPosition(holder)
            is MyViewHolder -> getViewHolderGoods(holder, position)
        }
    }

    private fun getViewHolderZeroPosition(holder: MyViewHolderFirst) {
        holder.address.text = orderViewModel.address.value
        holder.email.text = orderViewModel.email.value
        holder.phone.text = orderViewModel.phone.value
        holder.typePay.text = orderViewModel.typePay.value
        holder.status.text = orderViewModel.status.value
    }

    @SuppressLint("SetTextI18n")
    private fun getViewHolderGoods(holder: MyViewHolder, position: Int) {
        val context = holder.itemView.context
        holder.nameGoods.text = arrayModelOrderGood[position].nameGoods
        holder.priceGoods.text =
            arrayModelOrderGood[position].priceGoods.toString() + " " + arrayModelOrderGood[position].unit
        holder.totalGoods.text = quantityText(context, arrayModelOrderGood[position])
        if (arrayModelOrderGood[position].completeGoods >= arrayModelOrderGood[position].totalGoods) {
           holder.rollup.visibility = GONE}
        else{
           holder.rollup.visibility = View.VISIBLE
        }
        holder.mainFrame.setOnClickListener {
            if (holder.rollup.visibility == GONE){
                holder.rollup.visibility = View.VISIBLE}
            else if (holder.rollup.visibility == View.VISIBLE && arrayModelOrderGood[position].completeGoods >= arrayModelOrderGood[position].totalGoods){
                holder.rollup.visibility = GONE
            }
        }

        if (arrayModelOrderGood[position].commentGoods == "") {
            holder.commentGoods.visibility = GONE
        } else {
            holder.commentGoods.visibility = View.VISIBLE
            holder.commentGoods.text = arrayModelOrderGood[position].commentGoods
        }

        ServiceGlide().getImage(arrayModelOrderGood[position].id, holder.imageGoods, context)

        holder.buttonClear.setOnClickListener {
            holder.quantaty.setText("0")
        }

        holder.enterQuantity.setOnClickListener {
            holder.quant.visibility = View.VISIBLE
            holder.quantaty.setText(arrayModelOrderGood[position].completeGoods.toString())
        }

        holder.enter.setOnClickListener {
            var quantatyString: String = holder.quantaty.text.toString()
            if (quantatyString == "") {
                quantatyString = "0"
            }
            val newQuanty: Float = quantatyString.toFloat()
            arrayModelOrderGood[position].completeGoods = newQuanty
            holder.quant.visibility = View.GONE
            fragmentModelNew.updateAdapter(1, position)
        }

        holder.quantaty.setOnKeyListener(object : View.OnKeyListener {
            override fun onKey(p0: View?, keyCode: Int, p2: KeyEvent?): Boolean {
                if (keyCode == KeyEvent.KEYCODE_ENTER) {
                    var quantatyString: String = holder.quantaty.text.toString()
                    if (quantatyString == "") {
                        quantatyString = "0"
                    }
                    val newQuanty: Float = quantatyString.toFloat()
                    arrayModelOrderGood[position].completeGoods = newQuanty
                    holder.quant.visibility = View.GONE
                    fragmentModelNew.updateAdapter(1, position)
                    return true
                }
                return false
            }
        })


        holder.minusQuantity.setOnClickListener {
            var quantatyString: String = holder.quantaty.text.toString()
            if (quantatyString == "") {
                quantatyString = "0"
            }
            var newQuanty: Float = quantatyString.toFloat() - 1.0F
            if (newQuanty < 0.0F) {
                newQuanty = 0.0F
            }
            holder.quantaty.setText(newQuanty.toString())
            fragmentModelNew.updateAdapter(1, position)
        }

        holder.plusQuantity.setOnClickListener {
            var quantatyString: String = holder.quantaty.text.toString()
            if (quantatyString == "") {
                quantatyString = "0"
            }
            var newQuanty: Float = quantatyString.toFloat() + 1.0F
            if (newQuanty < 0.0F) {
                newQuanty = 0.0F
            }
            holder.quantaty.setText(newQuanty.toString())
            fragmentModelNew.updateAdapter(1, position)
        }
    }


    override fun getItemCount(): Int {
        return arrayModelOrderGood.size
    }

    private fun quantityText(context: Context, orderGoods: DataModelOrderGoods): Spannable {
        val quantityFull = orderGoods.totalGoods.toString()
        val quantityComplete = orderGoods.completeGoods.toString()

        val highlightingColor = if (orderGoods.completeGoods >= orderGoods.totalGoods) {
            context.getColor(R.color.green)
        } else {
            context.getColor(R.color.orange)
        }

        return SpannableStringBuilder()
            .append("Собрано ")
            .color(highlightingColor) { append("$quantityComplete из $quantityFull") }
    }

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) R.layout.first_order_goods_item else R.layout.order_goods_item
    }

}