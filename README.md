[![Java CI with Gradle](https://github.com/Papito-net/sql-api/actions/workflows/gradle.yml/badge.svg)](https://github.com/Papito-net/sql-api/actions/workflows/gradle.yml)

#### В целевом сервисе `app-deadline.jar` выявлены и задокументированы следующие дефекты:

* [API /api/transfer позволяет перевести сумму, превышающую текущий баланс карты списания](https://github.com/Papito-net/sql-api/issues/1)
* [API /api/transfer принимает отрицательную сумму перевода и списывает средства с карты получателя](https://github.com/Papito-net/sql-api/issues/2)

