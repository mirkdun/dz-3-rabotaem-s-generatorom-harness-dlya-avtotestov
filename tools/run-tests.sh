#!/bin/sh
set -eu

cd "$(CDPATH= cd "$(dirname "$0")/.." && pwd)"

usage() {
  printf "%s\n" "Usage: sh tools/run-tests.sh list | --allow-sut one CASE | --allow-sut group AREA | --allow-sut all" >&2
  exit 64
}
allow_sut=false
if [ "${1-}" = "--allow-sut" ]; then allow_sut=true; shift; fi
case "${1-}" in
  list)
    [ "$#" -eq 1 ] || usage
    printf '%s\n' 'login-success [login] Логин валидной парой'
    printf '%s\n' 'login-wrong-password [login] Неверный пароль'
    printf '%s\n' 'login-empty-password [login] Пароль не заполнен'
    printf '%s\n' 'login-wrong-username [login] Логин не существует'
    printf '%s\n' 'login-empty-username [login] Логин не заполнен'
    printf '%s\n' 'login-empty-credentials [login] Логин и пароль не заполнены'
    printf '%s\n' 'login-short-username [login] Логин короче минимума'
    printf '%s\n' 'login-short-password [login] Пароль короче минимума'
    printf '%s\n' 'registration-success [registration] Регистрация нового пользователя'
    printf '%s\n' 'registration-existing-username [registration] Регистрация существующего логина'
    printf '%s\n' 'registration-passwords-mismatch [registration] Пароли не совпадают'
    printf '%s\n' 'registration-empty-password [registration] Регистрация без пароля'
    printf '%s\n' 'registration-empty-username [registration] Регистрация без логина'
    printf '%s\n' 'registration-short-username [registration] Логин короче минимума при регистрации'
    printf '%s\n' 'registration-short-password [registration] Пароль короче минимума при регистрации'
    printf '%s\n' 'registration-empty-form [registration] Форма регистрации пустая'
    printf '%s\n' 'home-after-login [home] Главная после логина — каркас и приветствие'
    printf '%s\n' 'home-without-session [home] Главная без сессии — каркас без приветствия'
    exit 0 ;;
  one|group) [ "$#" -eq 2 ] || usage ;;
  all) [ "$#" -eq 1 ] || usage ;;
  *) usage ;;
esac

require_sut() {
  [ "$allow_sut" = true ] || {
    printf "%s\n" "BLOCKED: approve external SUT access and any selected registration writes before using --allow-sut." >&2
    exit 77
  }
}

case "$1:${2-}" in
  'one:login-success')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest.successfulLoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest.successfulLoginTest'
    ;;
  'one:login-wrong-password')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest.wrongPasswordLoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest.wrongPasswordLoginTest'
    ;;
  'one:login-wrong-username')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest.wrongUsernameLoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest.wrongUsernameLoginTest'
    ;;
  'one:login-empty-username')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest.emptyUsernameLoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest.emptyUsernameLoginTest'
    ;;
  'one:login-empty-password')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest.emptyPasswordLoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest.emptyPasswordLoginTest'
    ;;
  'one:login-empty-credentials')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest.emptyCredentialsLoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest.emptyCredentialsLoginTest'
    ;;
  'one:login-short-username')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest.shortUsernameLoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest.shortUsernameLoginTest'
    ;;
  'one:login-short-password')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest.shortPasswordLoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest.shortPasswordLoginTest'
    ;;
  'one:registration-success')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest.successfulRegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest.successfulRegistrationTest'
    ;;
  'one:registration-existing-username')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest.existingUsernameRegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest.existingUsernameRegistrationTest'
    ;;
  'one:registration-passwords-mismatch')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest.passwordsMismatchRegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest.passwordsMismatchRegistrationTest'
    ;;
  'one:registration-empty-password')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest.emptyPasswordRegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest.emptyPasswordRegistrationTest'
    ;;
  'one:registration-empty-username')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest.emptyUsernameRegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest.emptyUsernameRegistrationTest'
    ;;
  'one:registration-short-username')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest.shortUsernameRegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest.shortUsernameRegistrationTest'
    ;;
  'one:registration-short-password')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest.shortPasswordRegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest.shortPasswordRegistrationTest'
    ;;
  'one:registration-empty-form')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest.emptyFormRegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest.emptyFormRegistrationTest'
    ;;
  'one:home-after-login')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.HomeTest.homeLayoutAfterLoginTest'\'''
    exec gradle --offline test --tests 'tests.HomeTest.homeLayoutAfterLoginTest'
    ;;
  'one:home-without-session')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.HomeTest.anonymousHomeTest'\'''
    exec gradle --offline test --tests 'tests.HomeTest.anonymousHomeTest'
    ;;
  'group:login')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.LoginTest'\'''
    exec gradle --offline test --tests 'tests.LoginTest'
    ;;
  'group:registration')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.RegistrationTest'\'''
    exec gradle --offline test --tests 'tests.RegistrationTest'
    ;;
  'group:home')
    require_sut
    printf '%s\n' '+ gradle --offline test --tests '\''tests.HomeTest'\'''
    exec gradle --offline test --tests 'tests.HomeTest'
    ;;
  'all:')
    require_sut
    printf '%s\n' '+ gradle --offline test'
    exec gradle --offline test
    ;;
  *) usage ;;
esac
