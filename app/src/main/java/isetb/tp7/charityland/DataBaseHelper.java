package isetb.tp7.charityland;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DataBaseHelper extends SQLiteOpenHelper {
    public static  final int DATABASE_VERSION = 1;
    public static final String DATABASE_NAME = "charity_db";
//les colonnes de table actes
    public static final String TABLE_ACTES = "actes";
    public static final String COL_REFERENCE = "reference";
    public static final String COL_STATUS = "status";



    public static final String CREATE_ACTES_TABLE = "CREATE TABLE " + TABLE_ACTES + "("
            + COL_REFERENCE + " TEXT PRIMARY KEY, "
            + COL_STATUS + " TEXT NOT NULL) ";
    private SQLiteDatabase db;

    public DataBaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION );
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_ACTES_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF exists "+TABLE_ACTES);
    }
    public SQLiteDatabase open(){

        db=this.getWritableDatabase();
        return db;
    }

    public void addactes(Actes s ){
        open();
        ContentValues v =new ContentValues();
        v.put(COL_REFERENCE,s.getReference());
        v.put(COL_STATUS,s.getStatus());
        db.insert(TABLE_ACTES,null,v);
    }
}
