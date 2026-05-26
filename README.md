# TwStockDashboard

「台股行情看板」 — Android Kotlin app that aggregates three TWSE OpenAPI reports
into a single per-stock card list (open / high / low / close, change, monthly
average, volumes) and lets you sort by code.

## Features

- Daily quote card per listed stock: code, name, OHLC, change, monthly average price, transactions, traded volume / value.
- Closing-vs-monthly-average and positive / negative change use the Taiwan-market red-up / green-down convention.
- Tap a card to see P/E ratio, dividend yield, and price-to-book ratio.
- Toolbar filter → bottom sheet sort by code (ascending / descending; defaults to descending). Sort change auto-scrolls back to the top.
- Pull-to-refresh, error state with retry.
- Light / dark mode and landscape rotation supported; data and sort state survive configuration change.

## Tech

- Kotlin, Coroutines, StateFlow
- AndroidX + Material 3, XML layouts
- Retrofit + Moshi (reflection adapter)
- Jetpack Compose for a single small badge embedded via `ComposeView`
- JUnit 4 unit tests

## Architecture

MVVM + Repository, no DI framework.

```
data/
  api/         Retrofit service + DTOs
  repository/  StockRepository(Impl) — parallel fetch, delegates merge to mapper
domain/
  model/       StockDisplayItem, SortOption, Trend
  mapper/      StockMapper — joins three DTOs by Code into one UI model
ui/
  main/        MainActivity, ViewModel, Adapter, ViewHolder, dialogs, bottom sheet
  compose/     StockTrendBadge (the only Composable)
util/          NumberParser, UiTextFormatter
```

## Data source

TWSE OpenAPI v1 — `https://openapi.twse.com.tw/v1/`

| Endpoint | Purpose |
|---|---|
| `/exchangeReport/STOCK_DAY_ALL` | Daily quote (most card fields) |
| `/exchangeReport/STOCK_DAY_AVG_ALL` | Closing price + monthly average (red / green check) |
| `/exchangeReport/BWIBBU_ALL` | P/E, dividend yield, P/B (shown in dialog) |

`StockRepositoryImpl` runs the three calls with `async {}` on `Dispatchers.IO`.
Any single failure cancels the others and the ViewModel surfaces a retryable error state.

## Data flow

```
API → StockRepositoryImpl → StockMapper → ViewModel(StateFlow)
                                                  │
                                  MainActivity collects → render(state)
                                                  │
                        RecyclerView ─► StockCardViewHolder ─► XML + ComposeView
                                                  │
                        card tap        → StockInfoDialogFragment
                        toolbar filter  → SortBottomSheetDialogFragment
```

The ViewModel is obtained via `viewModels()` so it survives configuration changes;
rotation does not retrigger network calls. Sort is applied inside the ViewModel
against the cached list — no second fetch.

## Compose component

The only Composable is [`StockTrendBadge`](app/src/main/java/com/example/twstock/ui/compose/StockTrendBadge.kt),
shown in the top-right of each card. It is injected into the XML card through
`androidx.compose.ui.platform.ComposeView`, with `DisposeOnDetachedFromWindowOrReleasedFromPool`
to play nicely with RecyclerView recycling. Colours come from `colorResource` so
dark-mode values in `values-night/colors.xml` apply automatically.

The rest of the UI stays XML — Compose is here as a focused interop sample rather than a rewrite.

## UI / interaction

- Card: `MaterialCardView` with default Material ripple.
- Bottom sheet: `BottomSheetDialogFragment`, default Material slide-in / out.
- Sort change: `ListAdapter` + `DiffUtil`, change animations disabled
  (`SimpleItemAnimator.supportsChangeAnimations = false`) to keep reorders calm.

## Dark mode / rotation

- `values-night/` provides darkened up / down colours and theme.
- Activity uses the standard `viewModels()` lifecycle, so on rotation the list
  and selected sort survive — no spinner re-flash.

## Demo recording

Recording walkthrough and `adb screenrecord` commands live in
[docs/demo_script.md](docs/demo_script.md). Target length 60–90 s, upload to YouTube as Unlisted (not Shorts).

## Build

Requires Android Studio Iguana or newer and JDK 17.

```bash
./gradlew assembleDebug
```

Or open the folder directly in Android Studio. The launcher label is "台股行情看板".

## Test

```bash
./gradlew test
./gradlew lint
```

Unit tests:

- [`NumberParserTest`](app/src/test/java/com/example/twstock/util/NumberParserTest.kt) — comma-separated, `"--"`, blanks, signs, decimals.
- [`StockMapperTest`](app/src/test/java/com/example/twstock/domain/mapper/StockMapperTest.kt) — three-source join, missing BWIBBU, trend direction, change sign, code/name filtering.

## Future work

- Espresso UI tests for sort / dialog / refresh flows.
- DI (Hilt or Koin) once the wiring grows.
- Revisit launcher icon for monochrome themed-icon support.
- Local cache or paging if the dataset size grows.
