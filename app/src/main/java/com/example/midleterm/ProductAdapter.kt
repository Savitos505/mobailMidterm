import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.midleterm.Product
import com.example.midleterm.R

class ProductAdapter(
    private val products: List<Product>,
    private val onDetailsClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.ProductName)
        val priceText: TextView = itemView.findViewById(R.id.ProductPrice)
        val detailButton: Button = itemView.findViewById(R.id.ProductDetailButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.nameText.text = product.name
        holder.priceText.text = product.price

        holder.detailButton.setOnClickListener {
            onDetailsClick(product)
        }
    }

    override fun getItemCount(): Int = products.size
}