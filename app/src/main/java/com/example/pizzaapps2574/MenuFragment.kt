package com.example.pizzaapps2574

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pizzaapps2574.client.RetrofitClient
import com.example.pizzaapps2574.response.food.FoodResult
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MenuFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_menu, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ======================
        // SETUP RECYCLERVIEW
        // ======================
        recyclerView = view.findViewById(R.id.recyclerMenu)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        recyclerView.setHasFixedSize(true)

        // ======================
        // AMBIL DATA DARI API
        // ======================
        loadMenuFromApi()
    }

    private fun loadMenuFromApi() {
        RetrofitClient.instance.getFood().enqueue(object : Callback<FoodResult> {

            override fun onResponse(
                call: Call<FoodResult>,
                response: Response<FoodResult>
            ) {
                if (response.isSuccessful && response.body() != null) {

                    val menuList = response.body()!!.data

                    // Pasang adapter ke RecyclerView
                    recyclerView.adapter = AdapterMenu(menuList)

                    Log.d("FOOD_API", "Data berhasil dimuat: ${menuList.size} item")
                } else {
                    Log.e("FOOD_API", "Response gagal atau kosong")
                }
            }

            override fun onFailure(call: Call<FoodResult>, t: Throwable) {
                Log.e("FOOD_API", "Error API: ${t.message}")
            }
        })
    }
}
