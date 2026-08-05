import os
import sqlite3

script_dir = os.path.dirname(os.path.abspath(__file__))
db_path = os.path.join(script_dir, "login.sqlite")
try:
    conn = sqlite3.connect(db_path)
    c = conn.cursor()
    c.execute("SELECT name FROM sqlite_master WHERE type='table';")
    tables = c.fetchall()
    print("Tables:", [t[0] for t in tables])

    for table in tables:
        table_name = table[0]
        print(f"\nStructure of {table_name}:")
        c.execute(f"PRAGMA table_info({table_name});")
        for col in c.fetchall():
            print(f"  {col[1]} ({col[2]})")

        print(f"Data in {table_name}:")
        c.execute(f"SELECT * FROM {table_name};")
        for row in c.fetchall():
            print(f"  {row}")

    conn.close()
except Exception as e:
    print("Error:", e)
