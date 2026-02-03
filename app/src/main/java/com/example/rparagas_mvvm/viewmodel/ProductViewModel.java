package com.example.rparagas_mvvm.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.rparagas_mvvm.model.Product;
import com.example.rparagas_mvvm.R;

import java.util.ArrayList;
import java.util.List;

public class ProductViewModel extends ViewModel {

    private MutableLiveData<List<Product>> productList;

    public LiveData<List<Product>> getProducts() {
        if (productList == null) {
            productList = new MutableLiveData<>();
            loadProducts();
        }
        return productList;
    }

    private void loadProducts() {
        List<Product> products = new ArrayList<>();

        products.add(new Product(R.drawable.polo, "Polo Bleu", "₱7,200"));
        products.add(new Product(R.drawable.dior, "Dior", "₱5,600"));
        products.add(new Product(R.drawable.valentino, "Valentino", "₱7,900"));
        products.add(new Product(R.drawable.gucci, "Gucci Guilty", "₱11,200"));

        productList.setValue(products);
    }
}
