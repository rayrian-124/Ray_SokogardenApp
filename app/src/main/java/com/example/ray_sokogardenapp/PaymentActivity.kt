package com.example.ray_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.google.android.gms.common.api.Api
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here

        //variables for views
        val productNameTxt: TextView=findViewById(R.id.product_name)
        val productDescTxt: TextView=findViewById(R.id.product_description)
        val productCostTxt: TextView=findViewById(R.id.product_cost)
        val productImgView: ImageView=findViewById(R.id.product_photo)

        //retrieve  product info from internt
        val productName=intent.getStringExtra("product_name")
        val productCost=intent.getIntExtra("product_cost",0)
        val productDesc=intent.getStringExtra("product_description")
        val productImg=intent.getStringExtra("product_image")

        //pur product info in view
        productNameTxt.text=productName
        productDescTxt.text=productDesc
        productCostTxt.text="Ksh $productCost"

        //for image we define base url
        val imgurl="https://rianray.alwaysdata.net/static/images/$productImg"
        // use glide TO LOAD THE IMAGE from url above
        Glide.with(applicationContext)
            .load(imgurl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)
        // end of product image

        //handfle pay now
        //fines the view
        val  phoneEditText: EditText=findViewById(R.id.phonetxt)
        val payBtn: Button=findViewById(R.id.paybtn)

        //on click listener for pay btn
        payBtn.setOnClickListener {
            //create the data container
            val data= RequestParams()
            //retrieve
            val phone=phoneEditText.text.toString()
    if(phone.length !=12){
        Toast.makeText(applicationContext,"Enter valid number", Toast.LENGTH_SHORT)

    }else{
        //put
        data.put("phone",phone)
        data.put("amount",productCost)
        // define api end point for make payment
        val api="https://rianray.alwaysdata.net/api/make_payment"

        //get the helper to send data to the api
        val helper= ApiHelper(applicationContext)
        helper.post(api,data)
    }

        }
    }
}