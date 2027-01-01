package com.example.restaurante
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.restaurante.gestionpedidos.CuentaMesa
import com.example.restaurante.gestionpedidos.ItemMenu
import com.example.restaurante.gestionpedidos.ItemMesa
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.widget.SwitchCompat
import android.text.Editable
import android.text.TextWatcher


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //creamos los obejtos corrspondeintes a los platos
        val pastel = ItemMenu("Pastel de choclo",12000)
        val cazuela = ItemMenu("Cazuela", 10000)

        //creamos los pedidos
        val pedidoPastel = ItemMesa(pastel, 3)
        val pedidoCazuela = ItemMesa(cazuela,1)

        //creamos la cuenta correspondiente a la mesa
        val cuenta = CuentaMesa(1)

        //agregamos los pedidos a la cuenta de la mesa
        cuenta.agregarPedido(pedidoPastel)
        cuenta.agregarPedido(pedidoCazuela)

        //vinculamos los componentes de la interdaz XML con kotlin
        val edtCantidadPastel = findViewById<EditText>(R.id.edtCantidadPastel)
        val edtCantidadCazuela = findViewById<EditText>(R.id.edtCantidadCazuela)

        val txtSubtotalPastel = findViewById<TextView>(R.id.txtSubtotalPastel)
        val txtSubtotalCazuela = findViewById<TextView>(R.id.txtSubtotalCazuela)

        val txtTotalComida = findViewById<TextView>(R.id.txtTotalComida)
        val txtPropina = findViewById<TextView>(R.id.txtPropina)
        val txtTotalFinal = findViewById<TextView>(R.id.txtTotalFinal)

        val switchPropina = findViewById<SwitchCompat>(R.id.switchPropina)


        // Función encargada de actualizar todos los valores de la cuenta.
        fun actualizarCuenta() {

            // Obtenemos las cantidades ingresadas por el usuario.
            val cantidadPastel = edtCantidadPastel.text.toString().toIntOrNull() ?: 0
            val cantidadCazuela = edtCantidadCazuela.text.toString().toIntOrNull() ?: 0

            // Actualizamos las cantidades de los pedidos.
            pedidoPastel.cantidad = cantidadPastel
            pedidoCazuela.cantidad = cantidadCazuela

            // Calculamos los subtotales de cada plato.
            val subtotalPastel = pedidoPastel.calcularSubtotal()
            val subtotalCazuela = pedidoCazuela.calcularSubtotal()

            // Mostramos los subtotales en la interfaz.
            txtSubtotalPastel.text = "\$${subtotalPastel}"
            txtSubtotalCazuela.text = "\$${subtotalCazuela}"

            // Calculamos el total de comida.
            val totalComida = cuenta.calcularTotalSinPropina()

            // Calculamos la propina y el total final.
            val propina = if (switchPropina.isChecked) {
                cuenta.calcularPropina()
            } else {
                0
            }

            val totalFinal = totalComida + propina

            // Actualizamos los valores mostrados en pantalla.
            txtTotalComida.text = "\$${totalComida}"
            txtPropina.text = "\$${propina}"
            txtTotalFinal.text = "\$${totalFinal}"
        }


        // Detectamos cuando el usuario modifica la cantidad de Pastel de Choclo.
        edtCantidadPastel.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                actualizarCuenta()
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Detectamos cuando el usuario modifica la cantidad de Cazuela.
        edtCantidadCazuela.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
                actualizarCuenta()
            }

            override fun afterTextChanged(s: Editable?) {}
        })


        // Detectamos cuando el usuario activa o desactiva la propina.
        switchPropina.setOnCheckedChangeListener { _, isChecked ->

            // Actualizamos los valores de la cuenta.
            actualizarCuenta()
        }

        // Calculamos los valores iniciales al abrir la aplicación.
        actualizarCuenta()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}