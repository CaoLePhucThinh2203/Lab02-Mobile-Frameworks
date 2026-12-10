import 'package:flutter/material.dart';

void main() => runApp(const MyApp());

class MyApp extends StatelessWidget {
  const MyApp({super.key});
  @override
  Widget build(BuildContext context) {
    return const MaterialApp(home: CounterPage());
  }
}

class CounterPage extends StatefulWidget {
  const CounterPage({super.key});
  @override
  State<CounterPage> createState() => _CounterPageState();
}

class _CounterPageState extends State<CounterPage> {
  int _count = 0;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            const Text('Hello World – Flutter', style: TextStyle(fontSize: 24)),
            const Text('Họ tên: Cao Le Phuc Thinh'),
            const Text('MSSV: 24090024'),
            const SizedBox(height: 32),
            Text('$_count', style: const TextStyle(fontSize: 56)),
            const SizedBox(height: 24),
            Row(
              mainAxisAlignment: MainAxisAlignment.center,
              children: [
                ElevatedButton(onPressed: () => setState(() => _count--), child: const Text('−')),
                const SizedBox(width: 12),
                ElevatedButton(onPressed: () => setState(() => _count = 0), child: const Text('Reset')),
                const SizedBox(width: 12),
                ElevatedButton(onPressed: () => setState(() => _count++), child: const Text('+')),
              ],
            ),
          ],
        ),
      ),
    );
  }
}