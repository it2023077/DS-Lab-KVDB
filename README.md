Key-Value Database
===


---

List all entries:

```shell
curl -X GET http://localhost:8080/kv ; echo
```

---

Get entry:

```shell
curl.exe -X GET http://localhost:8080/kv/name ; echo
```

---

Insert entry:

```shell
curl.exe -X POST http://localhost:8080/kv/Nick -d "nicktsaous@gnail.com" ; echo
```

---

Update entry:

```shell
curl.exe -X PATCH http://localhost:8080/kv/foo -H "Content-Type: text/plain" -d "0.1.1" ; echo
```

---

Upsert entry:

```shell
curl.exe -X PATCH http://localhost:8080/kv/foo -H "Content-Type: text/plain" -d "0.1.1" ; echo
```

---

Delete entry:

```shell
curl.exe -X DELETE http://localhost:8080/kv/foo ; echo
```

---

