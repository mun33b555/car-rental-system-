package com.papercut.myapplication.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.papercut.myapplication.R
import com.papercut.myapplication.databinding.ItemCarBinding
import com.papercut.myapplication.domain.Car

class CarAdapter(
    private var cars: List<Car>,
    private val onCarClick: (Car) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    inner class CarViewHolder(val binding: ItemCarBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(car: Car) {
            binding.tvCarName.text = car.name
            binding.tvCarDescription.text = car.description
            binding.tvSeats.text = "${car.seats} Seats"
            binding.tvTransmission.text = car.transmission
            binding.tvPrice.text = "$${car.pricePerDay}/day"
            binding.chipCategory.text = car.category

            if (car.isAvailable) {
                binding.chipAvailability.text = "Available"
                binding.chipAvailability.setChipBackgroundColorResource(R.color.success)
            } else {
                binding.chipAvailability.text = "Rented"
                binding.chipAvailability.setChipBackgroundColorResource(R.color.error)
            }

            Glide.with(binding.ivCarImage.context)
                .load(car.imageUrl)
                .placeholder(R.drawable.ic_car)
                .error(R.drawable.ic_car)
                .centerCrop()
                .into(binding.ivCarImage)

            binding.root.setOnClickListener {
                onCarClick(car)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val binding = ItemCarBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        holder.bind(cars[position])
    }

    override fun getItemCount(): Int = cars.size

    fun updateData(newCars: List<Car>) {
        cars = newCars
        notifyDataSetChanged()
    }
}
