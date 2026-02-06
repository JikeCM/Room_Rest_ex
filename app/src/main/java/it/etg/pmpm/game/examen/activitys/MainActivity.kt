package it.etg.pmpm.game.examen.activitys

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.room.CoroutinesRoom
import androidx.room.Room
import it.etg.pmpm.game.examen.dao.ArcadeDatabase
import it.etg.pmpm.game.examen.dao.ArcadeEntity
import it.etg.pmpm.game.examen.databinding.ActivityMainBinding
import it.etg.pmpm.game.examen.rest.ArcadeAPIService
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    companion object {
        const val BASE_URL: String = "https://www.freetogame.com/api/games/"
        const val DB_NAME: String = "arcade_db"
        lateinit var db: ArcadeDatabase
    }

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ArrayAdapter<String>
    val juegos = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, juegos)
        binding.lvJuegos.adapter = adapter

        binding.btBuscarJuegos.setOnClickListener {
            cargarJuegos()
        }

        crearDatabase()
    }

    private fun crearDatabase() {
        db = Room.databaseBuilder(
            this,
            ArcadeDatabase::class.java,
            DB_NAME
        )
            .build()
    }

    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private fun cargarJuegos() {
        CoroutineScope(Dispatchers.IO).launch {
            val ArcadeDao = db.ArcadeDao()
            val call = getRetrofit().create(ArcadeAPIService::class.java).getJuegos()

            if(call.isSuccessful){
                val listaApi = call.body()
                if (listaApi!=null){
                    for (juego in listaApi){
                        val entity = ArcadeEntity(
                            id = juego.id,
                            title = juego.title,
                            genre = juego.genre
                        )
                        ArcadeDao.Insert(entity)
                    }
                }
            }
            val listaDB = ArcadeDao.getAll()
            val datos = ArrayList<String>()
            for (j in listaDB){
                datos.add(j.title)
                datos.add(j.genre)
            }
            runOnUiThread {
                juegos.clear()
                juegos.addAll(datos)
                adapter.notifyDataSetChanged()
            }
        }

    }
}

