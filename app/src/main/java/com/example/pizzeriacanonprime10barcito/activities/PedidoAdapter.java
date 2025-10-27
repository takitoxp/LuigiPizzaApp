package com.example.pizzeriacanonprime10barcito.activities;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import com.example.pizzeriacanonprime10barcito.R;
import com.example.pizzeriacanonprime10barcito.api.PedidoApi;
import com.example.pizzeriacanonprime10barcito.dto.PedidoDTO;
import com.example.pizzeriacanonprime10barcito.model.Pedido;
import com.example.pizzeriacanonprime10barcito.retroFit.RetrofitClient;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PedidoAdapter extends RecyclerView.Adapter<PedidoAdapter.PedidoViewHolder> {

    private List<PedidoDTO> listaPedidos;
    private Context context;
    public PedidoAdapter(Context context, List<PedidoDTO> listaPedidos) {
        this.context = context; // ahora sí
        this.listaPedidos = listaPedidos;
    }

    @NonNull
    @Override
    public PedidoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pedido, parent, false);
        return new PedidoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PedidoViewHolder holder, int position) {
        PedidoDTO pedido = listaPedidos.get(position);
        holder.txtCliente.setText("Cliente: " + pedido.getCliente());
        holder.txtDireccion.setText("Dirección: " + pedido.getDireccionEntrega());
        holder.txtTotal.setText("Total: $" + pedido.getTotal());
        holder.txtEstado.setText("Estado: " + pedido.getEstado());
//hola guzman uwu
        // Spinner de estado
        String[] estados = {"PENDIENTE", "EN_PREPARACION", "PAGADO"};
        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(context, android.R.layout.simple_spinner_item, estados);
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        holder.spinnerEstado.setAdapter(adapterSpinner);

        // Seleccionar el estado actual
        int selectedIndex = java.util.Arrays.asList(estados).indexOf(pedido.getEstado());
        if(selectedIndex >= 0) holder.spinnerEstado.setSelection(selectedIndex);

        holder.btnTicket.setOnClickListener(v -> {
            pedido.setEstado("PAGADO");
            generarPDFTicket(pedido.getCliente(), pedido.getDireccionEntrega(), pedido.getTotal());

        });
//hola guzman :v

        /*
        *
        *
        *
        *
        *
        *
        * */
        holder.spinnerEstado.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                String nuevoEstado = estados[pos];
                if (!nuevoEstado.equals(pedido.getEstado())) {
                    PedidoApi apiService = RetrofitClient.getClient().create(PedidoApi.class);
                    Call<Pedido> call = apiService.actualizarEstado(pedido.getId(), nuevoEstado);

                    call.enqueue(new Callback<Pedido>() {
                        @Override
                        public void onResponse(Call<Pedido> call, Response<Pedido> response) {
                            if(response.isSuccessful()) {
                                Toast.makeText(context, "Estado actualizado a " + nuevoEstado, Toast.LENGTH_SHORT).show();
                                pedido.setEstado(nuevoEstado);
                            } else {
                                Toast.makeText(context, "Error al actualizar estado", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<Pedido> call, Throwable t) {
                            Toast.makeText(context, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        holder.btnEliminarPedido.setOnClickListener(v -> {
            PedidoApi apiService = RetrofitClient.getClient().create(PedidoApi.class);
            Call<Void> call = apiService.eliminarPedido(pedido.getId());

            call.enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(context, "Pedido eliminado", Toast.LENGTH_SHORT).show();
                        int position = holder.getAdapterPosition();
                        listaPedidos.remove(position);
                        notifyItemRemoved(position);
                    } else {
                        Toast.makeText(context, "Error al eliminar pedido", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                    Toast.makeText(context, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    @Override
    public int getItemCount() {
        return listaPedidos.size();
    }
    private void generarPDFTicket(String nombreCliente, String direccion, double total) {
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(400, 600, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);

        Canvas canvas = page.getCanvas();
        Paint paint = new Paint();
        Paint linePaint = new Paint();

        int y = 40;

        // Fondo blanco
        paint.setColor(0xFFFFFFFF);
        canvas.drawRect(0, 0, pageInfo.getPageWidth(), pageInfo.getPageHeight(), paint);

        // Título
        String titulo = "TICKET DE PEDIDO";
        paint.setColor(0xFFFF9800); // color de fondo del título (naranja)
        float left = 0;
        float top = y - 15;
        float right = pageInfo.getPageWidth();
        float bottom = y + 15;
        canvas.drawRect(left, top, right, bottom, paint);
        paint.setColor(0xFFFFFFFF); // color del texto (blanco)
        paint.setTextSize(16);
        canvas.drawText(titulo, 50, y, paint);
        y += 40;

        // Línea separadora
        linePaint.setColor(0xFFBDBDBD);
        linePaint.setStrokeWidth(2);
        canvas.drawLine(20, y, pageInfo.getPageWidth() - 20, y, linePaint);
        y += 30;

        // Datos del cliente
        paint.setColor(0xFF212121);
        paint.setTextSize(16);
        paint.setFakeBoldText(false);
        canvas.drawText("Cliente: " + nombreCliente, 20, y, paint);
        y += 25;
        canvas.drawText("Dirección: " + direccion, 20, y, paint);
        y += 25;

        // Línea separadora
        linePaint.setStrokeWidth(1);
        canvas.drawLine(20, y, pageInfo.getPageWidth() - 20, y, linePaint);
        y += 25;

        // Total
        paint.setColor(0xFF4CAF50);
        paint.setTextSize(18);
        paint.setFakeBoldText(true);
        canvas.drawText("TOTAL: $" + total, 20, y, paint);
        y += 40;

        // Mensaje final
        paint.setColor(0xFF616161);
        paint.setTextSize(14);
        paint.setFakeBoldText(false);
        canvas.drawText("¡Gracias por tu compra!", 20, y, paint);
        y += 20;
        canvas.drawText("🍕 Vuelve pronto 🍕", 20, y, paint);

        pdfDocument.finishPage(page);

        // Guardar en Downloads
        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                + "/ticket_" + nombreCliente.replace(" ", "_") + ".pdf";
        File file = new File(path);
        try {
            pdfDocument.writeTo(new FileOutputStream(file));
            Toast.makeText(context, "Ticket generado en: " + path, Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(context, "Error al generar ticket", Toast.LENGTH_SHORT).show();
        }

        pdfDocument.close();
    }
    static class PedidoViewHolder extends RecyclerView.ViewHolder {
        TextView txtCliente, txtDireccion, txtTotal, txtEstado;

        Spinner spinnerEstado;
        Button btnEliminarPedido, btnTicket;
        public PedidoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCliente = itemView.findViewById(R.id.txtCliente);
            txtDireccion = itemView.findViewById(R.id.txtDireccion);
            txtTotal = itemView.findViewById(R.id.txtTotal);
            txtEstado = itemView.findViewById(R.id.txtEstado);
            spinnerEstado = itemView.findViewById(R.id.spinnerEstado);
            btnEliminarPedido = itemView.findViewById(R.id.btnEliminarPedido);
            btnTicket = itemView.findViewById(R.id.btnTicket);
        }
    }
}
