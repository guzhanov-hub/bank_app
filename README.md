Приложение для работы банкомата

Дамп БД лежит в /resources/Database/dump-postgres-202512091027.sql

Скрипты для сождания базы данных не из дампа:

База данных postgres (дефолтная при установке postgresql)

Имя пользователя postgres

Пароль postgres

-- DROP TABLE public.balance;

CREATE TABLE public.balance (
	id int8 GENERATED ALWAYS AS IDENTITY( INCREMENT BY 1 MINVALUE 1 MAXVALUE 9223372036854775807 START 1 CACHE 1 NO CYCLE) NOT NULL,
	user_id int8 NOT NULL,
	balance numeric DEFAULT 0 NOT NULL,
	CONSTRAINT balance_pk PRIMARY KEY (id)
);

-- DROP TABLE public.operations;

CREATE TABLE public.operations (
	id int8 GENERATED ALWAYS AS IDENTITY( INCREMENT BY 1 MINVALUE 1 MAXVALUE 9223372036854775807 START 1 CACHE 1 NO CYCLE) NOT NULL,
	oper_date timestamp DEFAULT CURRENT_TIMESTAMP NOT NULL,
	summa numeric NULL,
	oper_type varchar NULL,
	user_id int8 NULL,
	CONSTRAINT operations_pk PRIMARY KEY (id)
);

-- DROP TABLE public.users;

CREATE TABLE public.users (
	id int8 GENERATED ALWAYS AS IDENTITY( INCREMENT BY 1 MINVALUE 1 MAXVALUE 9223372036854775807 START 1 CACHE 1 NO CYCLE) NOT NULL,
	user_name varchar NOT NULL,
	CONSTRAINT user_pk PRIMARY KEY (id)
);

INSERT INTO public.users (user_name) VALUES
	 ('Иванов Иван Иванович'),
	 ('Петров Петр Петрович');

Запросы для Postman:
GET http://localhost:8080/getBalance/1

PUT http://localhost:8080/getOperationList
В теле запроса 
{
	"userId": 1,
    "startDate": "2025-12-01",
    "endDate": "2025-12-12"
}

POST http://localhost:8080/takeMoney
В теле запроса
{
	"userId": 1,
    "summa": 200
}
POST http://localhost:8080/putMoney
В теле запроса 
{
	"userId": 1,
    "summa": 200
}
POST http://localhost:8080/transferMoney
В теле запроса 
{
	"sender": 1,
    "recipient": 2,
    "summa": 500
}   
