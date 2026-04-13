create table product (
    product_id serial primary key,
    product_name varchar(100) not null unique,
    product_price float not null check (product_price > 0),
    product_title varchar(200) not null,
    product_created date not null,
    product_catalog varchar(100) not null,
    product_status boolean default true
);
create or replace function get_all_products()
returns table (
    id int, name varchar, price float, title varchar,
    created date, catalog varchar, status boolean
)
as $$
begin
    return query select * from product;
end;
$$ language plpgsql;

create or replace function check_catalog(cat varchar)
returns boolean as $$
begin
    return exists (
        select 1 from product where product_catalog = cat
    );
end;
$$ language plpgsql;

create or replace procedure add_product(
    p_name varchar,
    p_price float,
    p_title varchar,
    p_created date,
    p_catalog varchar
)
language plpgsql
as $$
begin
    insert into product(product_name, product_price, product_title, product_created, product_catalog)
    values (p_name, p_price, p_title, p_created, p_catalog);
end;
$$;

create or replace procedure update_product(
    p_id int,
    p_name varchar,
    p_price float,
    p_title varchar,
    p_catalog varchar
)
language plpgsql
as $$
begin
    update product
    set product_name = p_name,
        product_price = p_price,
        product_title = p_title,
        product_catalog = p_catalog
    where product_id = p_id;
end;
$$;

create or replace procedure delete_product(p_id int)
language plpgsql
as $$
begin
    delete from product where product_id = p_id;
end;
$$;

create or replace function get_product_by_id(p_id int)
returns table (
    id int, name varchar, price float, title varchar,
    created date, catalog varchar, status boolean
)
as $$
begin
    return query select * from product where product_id = p_id;
end;
$$ language plpgsql;

create or replace function search_product(p_name varchar)
returns table (
    id int, name varchar, price float, title varchar,
    created date, catalog varchar, status boolean
)
as $$
begin
    return query
    select * from product where product_name ilike '%' || p_name || '%';
end;
$$ language plpgsql;

create or replace function stats_by_catalog()
returns table (catalog varchar, total int)
as $$
begin
    return query
    select product_catalog, count(*)
    from product
    group by product_catalog;
end;
$$ language plpgsql;
