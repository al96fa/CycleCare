# انتشار در GitHub

1. در github.com وارد حساب خود شوید و روی **New repository** بزنید.
2. نام `CycleCare` را وارد کنید؛ در شروع بهتر است Private باشد.
3. مخزن را بدون README و فایل‌های اولیه بسازید، چون این پروژه README دارد.
4. ZIP را روی رایانه استخراج کنید.
5. در پوشه پروژه ترمینال باز کنید و اجرا کنید:

```bash
git init
git add .
git commit -m "Initial CycleCare project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/CycleCare.git
git push -u origin main
```

به‌جای `YOUR-USERNAME` نام کاربری GitHub خود را قرار دهید. اگر Git درخواست احراز هویت کرد، از ورود امن GitHub یا Personal Access Token استفاده کنید؛ رمز حساب را در کد یا فایل‌ها ننویسید.
