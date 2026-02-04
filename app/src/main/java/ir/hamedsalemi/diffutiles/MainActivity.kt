package ir.hamedsalemi.diffutiles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import ir.hamedsalemi.diffutiles.databinding.ActivityMainBinding


class MainActivity : ComponentActivity() {
    private lateinit var binding: ActivityMainBinding
    private val userAdapter by lazy { UserAdapter() }
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        loadData()

        //setData
        userAdapter.differ.submitList(loadData())
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = userAdapter
        }

    }


    private fun loadData(): MutableList<UserModel> {
        val users: MutableList<UserModel> = mutableListOf()

        users.add(UserModel(1, "Hamed", 35))
        users.add(UserModel(2, "Fahim", 35))
        users.add(UserModel(3, "Ramila", 7))
        users.add(UserModel(4, "Nila", 1))
        users.add(UserModel(5, "Ileya", 0))

        return users
    }
}